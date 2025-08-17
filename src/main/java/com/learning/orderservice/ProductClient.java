package com.learning.orderservice;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/products/{id}")
    String getProductById(@PathVariable String id);
}


// Feign client without service discovery
//@FeignClient(name = "product-service", url = "${my.product-service.url}")
//public interface ProductClient {
//
//    @GetMapping("/products/{id}")
//    String getProductId(@PathVariable String id);
//    // no logic, just told what to do, no implementation required.
//    // Feign client framework has provided its implementation, to get its object used when we called@Autowired it in OrderController.
//
//}
