package com.pulselocalai.sampleapp.controller;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    @Value("${spring.application.name:default-app}")
    private String appName;

    public TestController() {}

    @PostMapping("/v2/test")
    public ResponseEntity<String> test(@RequestBody Map<String, Object> event) {
            String value = event.get("missingKey").toString();
            event.put("app_name", appName);
            event.put("timestamp", LocalDateTime.now().toString());
            return ResponseEntity.ok("Success");
    }
}
