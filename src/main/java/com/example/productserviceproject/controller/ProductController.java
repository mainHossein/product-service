package com.example.productserviceproject.controller;

import com.example.productserviceproject.entity.Client;
import com.example.productserviceproject.entity.MetaData;
import com.example.productserviceproject.entity.ResultObject;
import com.example.productserviceproject.entity.Status;
import com.example.productserviceproject.model.ProductDtoPost;
import com.example.productserviceproject.model.ProductDtoUpdate;
import com.example.productserviceproject.repository.ResultObjectRepository;
import com.example.productserviceproject.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final ResultObjectRepository resultObjectRepository;

    private ResultObject result;
    private Client client;
    private Status status;
    private MetaData metaData;

    @GetMapping("/{productId}")
    public ResponseEntity<ResultObject> getProduct(@PathVariable long productId, HttpServletRequest request) {
        result = new ResultObject();
        client = new Client();
        status = new Status();
        metaData = new MetaData();
        HttpStatus httpStatus;
        if (productService.idExists(productId)){
            result.setProductDtoGet(productService.getProduct(productId));
            status.setStatusCode(200);
            status.setMessage("Product found");
            httpStatus = HttpStatus.OK;
        } else {
            result.setProductDtoGet(null);
            status.setStatusCode(404);
            status.setMessage("Product not found");
            httpStatus = HttpStatus.NOT_FOUND;
        }
        return getResultObjectResponseEntity(httpStatus, request);
    }

    @PostMapping
    public ResponseEntity<ResultObject> postProduct (@RequestBody @Valid ProductDtoPost productDtoPost,
                                                     HttpServletRequest request) {
        result = new ResultObject();
        client = new Client();
        status = new Status();
        metaData = new MetaData();
        HttpStatus httpStatus = HttpStatus.CREATED;
        status.setStatusCode(201);
        status.setMessage("Product created!");
        result.setProductDtoGet(productService.postProduct(productDtoPost));
        return getResultObjectResponseEntity(httpStatus, request);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ResultObject> putProduct (@PathVariable long productId,
                                                    @RequestBody @Valid ProductDtoUpdate productDtoUpdate,
                                                    HttpServletRequest request) {
        result = new ResultObject();
        client = new Client();
        status = new Status();
        metaData = new MetaData();
        HttpStatus httpStatus;
        if (productService.idExists(productId)){
            result.setProductDtoGet(productService.putProduct(productId, productDtoUpdate));
            status.setStatusCode(202);
            status.setMessage("Accepted!");
            httpStatus = HttpStatus.ACCEPTED;
        } else {
            result.setProductDtoGet(null);
            status.setStatusCode(404);
            status.setMessage("Product not found");
            httpStatus = HttpStatus.NOT_FOUND;
        }
        return getResultObjectResponseEntity(httpStatus, request);
    }

    @PatchMapping("{productId}")
    public ResponseEntity<ResultObject> patchProduct (@PathVariable long productId,
                                                      @RequestBody @Valid ProductDtoUpdate productDtoUpdate,
                                                      HttpServletRequest request) {
        result = new ResultObject();
        client = new Client();
        status = new Status();
        metaData = new MetaData();
        HttpStatus httpStatus;
        if (productService.idExists(productId)){
            result.setProductDtoGet(productService.patchProduct(productId, productDtoUpdate));
            status.setStatusCode(202);
            status.setMessage("Accepted!");
            httpStatus = HttpStatus.ACCEPTED;
        } else {
            result.setProductDtoGet(null);
            status.setStatusCode(404);
            status.setMessage("Product not found");
            httpStatus = HttpStatus.NOT_FOUND;
        }
        return getResultObjectResponseEntity(httpStatus, request);
    }

    @DeleteMapping("{productId}")
    public ResponseEntity<ResultObject> deleteProduct (@PathVariable long productId,
                                                       HttpServletRequest request) {
        result = new ResultObject();
        client = new Client();
        status = new Status();
        metaData = new MetaData();
        HttpStatus httpStatus;
        if (productService.idExists(productId)){
            productService.deleteProduct(productId);
            status.setStatusCode(200);
            status.setMessage("Ok!");
            httpStatus = HttpStatus.OK;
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
            client.setClientIp("localhost");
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
