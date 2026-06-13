package com.example.jtdemo.controller;

import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
public class ServiceAController {

    private final RestClient restClient;

    public ServiceAController() {
        ClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory();
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:18080")
                .requestFactory(requestFactory)
                .build();
    }

    @GetMapping("/service-a")
    public String serviceA() {
        String message = "服务A被调用，即将调用服务B";
        System.out.println("service A 被调用");
        // 调用服务B
        String serviceBResponse = restClient.get()
                .uri("/service-b")
                .retrieve()
                .body(String.class);
        
        return message + "\n" + serviceBResponse;
    }
}
