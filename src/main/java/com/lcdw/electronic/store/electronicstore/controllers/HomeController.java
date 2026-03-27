package com.lcdw.electronic.store.electronicstore.controllers;

import lombok.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class HomeController {

    @GetMapping
    public String testing()
    {
        return "Welcome to Electronic Store";
    }

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class ApiResponseMessage {
        private String  message;
        private boolean success;
        private HttpStatus status;
    }
}
