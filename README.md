# product-service
The service related to product management

base url: http://localhost:8080

1-get product :

    end point : /products/{product_id}

    path variables :
        product_id ->
            type : Long

    query params : null

    data : null
    
    headers : null

    example:
        request :
            curl -X GET http://localhost:8080/products/1
        response : 
            {
                "productDtoGet":{
                    "id":1,
                    "brand":"HP",
                    "model":"Ryzen 7,8GB, 1TB SSD, RTX 3050",
                    "price":1771.69
                },
                "metaData":{
                    "requestId":"993115fe-377e-4a5d-be37-f787e8943808",
                    "status":{
                        "statusCode":200,
                        "message":"Product found"}
                    }
            }

2-post product :

    end point : /products

    path variables : null

    query params : null

    data :
        {
            brand ->
                type : String
            model ->
                type : String
            price ->
                type : Double
            quantity ->
                type ; Integer
        }
    
    headers :
        Content-Type : application/json

    example:
        request :
            curl -X POST http://localhost:8080/products
            -d 
                '{
                    "brand":"HP",
                    "model":"Ryzen 7, 8GB, 1TB SSD, RTX 3050",
                    "price":1771.69,
                    "quantity":542
                '}
            -H 
                "Content-Type: application/json"
        response : 
            {
                "productDtoGet":{
                    "id":1006,
                    "brand":"HP",
                    "model":"Ryzen 7, 8GB, 1TB SSD, RTX 3050",
                    "price":1771.69
                },
                "metaData":{
                    "requestId":"2d054297-388b-476b-917b-afb9197528b5",
                    "status":{
                        "statusCode":201,
                        "message":"Product created!"
                    }
                }
            }

3-put product :

    end point : /products/{product_id}

    path variables : 
        product_id ->
            type : Long

    query params : null

    data :
        {
            brand ->
                type : String
            model ->
                type : String
            price ->
                type : Double
        }
    
    headers :
        Content-Type : application/json

    example:
        request :
            curl -X PUT http://localhost:8080/products/1006
            -d 
                '{
                    "brand":"Asus",
                    "model":"tuf",
                    "price":1232.74
                }'
            -H 
                "Content-Type: application/json"
        response : 
            {
                "productDtoGet":{
                    "id":1006,
                    "brand":"Asus",
                    "model":"tuf",
                    "price":1232.74
            },
                "metaData":{
                    "requestId":"80701de8-e199-4452-8d60-64c12773d312",
                    "status":{
                        "statusCode":202,
                        "message":"Accepted!"
                    }
                }
            }


4-patch product :

    end point : /products/{product_id}

    path variables : 
        product_id ->
            type : Long

    query params : null

    data :
        {
            brand(OPTIONAL) ->
                type : String
            model(OPTIONAL) ->
                type : String
            price(OPTIONAL) ->
                type : Double
        }
    
    headers :
        Content-Type : application/json

    example:
        request :
            curl -X PATCH http://localhost:8080/products/1006 
            -d 
                '{
                    "price" : 878.99
                }' 
            -H 
                "Content-Type: application/json"
        response : 
            {
                "productDtoGet":{
                    "id":1006,
                    "brand":"Asus",
                    "model":"tuf",
                    "price":878.99
                },
                "metaData":{
                    "requestId":"c3ef76c1-1033-4dd3-81c7-605784a35a6d",
                    "status":{
                        "statusCode":202,
                        "message":"Accepted!"
                    }
                }
            }

5-delete product :

    end point : /products/{product_id}

    path variables : 
        product_id ->
            type : Long

    query params : null

    data : null
    
    headers : null

    example:
        request :
            curl -X DELETE http://localhost:8080/products/1006

        response : 
            {
                "productDtoGet":null,
                "metaData":{
                    "requestId":"c324d6e5-71b3-4d28-9c92-5408b7450860",
                    "status":{
                        "statusCode":200,
                        "message":"Ok!"
                    }
                }
            }