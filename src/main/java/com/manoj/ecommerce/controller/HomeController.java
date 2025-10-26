package com.manoj.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HomeController {

    @GetMapping("/health")
    public ResponseEntity<Map<String,String>> health() {
        return ResponseEntity.ok(Map.of("status","UP","service","ecommerce-backend")); 
    }

    @GetMapping("/products/sample")
    public ResponseEntity<Map<String,Object>> sampleProduct() {
        return ResponseEntity.ok(Map.of("id",1,"name","Sample Product","price",19.99));
    }
}
