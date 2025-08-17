package com.learning.orderservice;


import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    RestClient restClient;

    @Autowired
    ProductClient productClient;

    @Autowired
    DiscoveryClient discoveryClient;

    @Autowired
    OrderService orderService;

    @GetMapping("/{id}")
    public ResponseEntity<String> callProductAPI(@PathVariable String id){
        orderService.invokeProductAPI(id);

        return ResponseEntity.ok("Order Call Successful new one..");
    }

//    // service discovery with rest template, you have to handle load balancing part
//    public void callProductAPI(String id){
//        RestTemplate restTemplate = new RestTemplate();
//
//        List<ServiceInstance> instances = discoveryClient.getInstances("product-service");
//        URI uri = instances.get(0).getUri();
//
//        String response = restTemplate.getForObject(uri+"/products/"+id, String.class);
//        System.out.println("Response from product API using Eureka Service Discovery : "+ response);
//    }

    // using Feign Client, very simple
//    @GetMapping("/{id}")
//    public ResponseEntity<String> getOrder(@PathVariable String id){
//        String responseFromProductApi = productClient.getProductById(id);
//        System.out.println("Response from product api call using Feign Client with Service Discovery is  : "+ responseFromProductApi);
//
//        return  ResponseEntity.ok("Order Call Successful");
//    }


//    // using RestClient, better approach
//    @GetMapping("/{id}")
//    public ResponseEntity<String> getOrder(@PathVariable String id){
//
//        String response = restClient
//                .get()
//                .uri("http://localhost:8082/products/"+id)
//                .retrieve()
//                .onStatus( response1 -> {
//                    if(response1.getStatusCode().is4xxClientError()){
//                        throw  new MyCustomException("Invalid Request Passed.");
//                    } else if (response1.getStatusCode().is5xxServerError()){
//                        throw new NullPointerException("Something wring at server.");
//                    }
//                    return false;
//                })
//                .body(String.class);
//
//        System.out.println("Response from Product API using RestClient: " + response);
//
//        return ResponseEntity.ok("Order Call Successful.");
//    }

//    // using RestTemplate (Springboot legacy way)
//    @GetMapping("/{id}")
//    public ResponseEntity<String> getOrder(@PathVariable String id){
//        ResponseEntity responseEntity = restTemplate.getForEntity("http://localhost:8082/products/"+id, String.class);
//
//        String response = restTemplate.getForObject("http://localhost:8082/products/"+id, String.class);
//        System.out.println("Response from Product API : " + response);
//
////        return  responseEntity;
//        return ResponseEntity.ok("Order Call Successful.");
//    }

    // Plain Java Call
//    @GetMapping("/{id}")
//    public ResponseEntity<String> getOrder(@PathVariable String id){
//        HttpURLConnection httpURLConnection = null;
//
//        try{
//
//            String url = "http://localhost:8082/products/"+id;
//
//            URL obj = new URL(url);
//
//            httpURLConnection = (HttpURLConnection) obj.openConnection();
//            httpURLConnection.setRequestMethod("GET");
//            httpURLConnection.setRequestProperty("Accept", "application/json");
//
//            httpURLConnection.setConnectTimeout(100);
//            httpURLConnection.setReadTimeout(500);
//
//
//            BufferedReader in = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
//            StringBuilder response = new StringBuilder();
//
//            String responseLine;
//
//            while ((responseLine = in.readLine()) != null){
//                response.append(responseLine);
//            }
//            in.close();
//            System.out.println("Response : "+response.toString());
//
//        } catch (Exception e){
//            System.out.println("Entered Exception. "+ e);
//            e.fillInStackTrace();
//        } finally {
//            if(httpURLConnection != null)
//                httpURLConnection.disconnect();
//        }
//
//        return ResponseEntity.ok("Order Call successful. ");
//    }
}
