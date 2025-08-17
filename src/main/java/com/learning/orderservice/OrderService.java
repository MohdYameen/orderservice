package com.learning.orderservice;


import com.netflix.discovery.converters.Auto;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    ProductClient productClient;

    @RateLimiter(name ="productRateLimiter", fallbackMethod = "rateLimiterFallback")
    public void invokeProductAPI(String id){
        String response = productClient.getProductById(id);
        System.out.println("Response from product api with ratelimiter is  : "+response);
    }

    public void rateLimiterFallback(String id, Throwable t){
        System.out.println("Rate limit exceed, Try again later.");
    }
}
