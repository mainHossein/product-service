package com.example.productserviceproject.controller;

import com.example.productserviceproject.entity.Client;
import com.example.productserviceproject.entity.MetaData;
import com.example.productserviceproject.entity.ResultObject;
import com.example.productserviceproject.entity.Status;
import com.example.productserviceproject.repository.ResultObjectRepository;
import com.example.productserviceproject.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final ProductService productService;
    private final ResultObjectRepository resultObjectRepository;

    private ResultObject result;
    private Client client;
    private Status status;
    private MetaData metaData;

    @GetMapping("/increase/{productId}")
    public ResponseEntity<ResultObject> increaseInventory(@PathVariable long productId,
                                                          @RequestParam @Valid @NotNull int quantity,
                                                          HttpServletRequest request) {
        result = new ResultObject();
        result.setProductDtoGet(null);
        client = new Client();
        status = new Status();
        metaData = new MetaData();
        HttpStatus httpStatus;
        if (productService.idExists(productId)) {
            productService.increaseInventory(productId, quantity);
            status.setStatusCode(202);
            status.setMessage("Inventory increased " + quantity + " units!");
            httpStatus = HttpStatus.ACCEPTED;

        } else {
            status.setStatusCode(404);
            status.setMessage("Product not found");
            httpStatus = HttpStatus.NOT_FOUND;
        }
        return getResultObjectResponseEntity(httpStatus, request);
    }

    @GetMapping("/decrease/{productId}")
    public ResponseEntity<ResultObject> decreaseInventory(@PathVariable long productId,
                                                          @RequestParam  @NotNull int quantity,
                                                          HttpServletRequest request) {
        result = new ResultObject();
        result.setProductDtoGet(null);
        client = new Client();
        status = new Status();
        metaData = new MetaData();
        HttpStatus httpStatus;
        if (productService.idExists(productId)) {
            if (productService.inventoryExists(productId, quantity)) {
                productService.decreaseInventory(productId, quantity);
                status.setStatusCode(202);
                status.setMessage("Inventory decreased " + quantity + " units!");
                httpStatus = HttpStatus.ACCEPTED;
            } else {
                status.setStatusCode(422);
                status.setMessage("This quantity is more than inventory");
                httpStatus = HttpStatus.UNPROCESSABLE_ENTITY;
            }

        } else {
            status.setStatusCode(404);
            status.setMessage("Product not found");
            httpStatus = HttpStatus.NOT_FOUND;
        }
        return getResultObjectResponseEntity(httpStatus, request);
    }

    private ResponseEntity<ResultObject> getResultObjectResponseEntity(HttpStatus httpStatus,
                                                                       HttpServletRequest request) {
        if (request.getRemoteAddr().equals("0:0:0:0:0:0:0:1")) {
            client.setClientIp("127.0.0.1");
        } else {
            client.setClientIp(request.getRemoteAddr());
        }
        client.setHttpMethod(request.getMethod());
        metaData.setClient(client);
        metaData.setStatus(status);
        result.setMetaData(metaData);
        ResultObject savedResult = resultObjectRepository.save(result);
        result.getMetaData().setRequestId(savedResult.getTransactionId());
        return new ResponseEntity<>(result, httpStatus);
    }

}
