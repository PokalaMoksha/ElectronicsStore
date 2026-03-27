package com.lcdw.electronic.store.electronicstore.controllers;
import lombok.*;
import org.springframework.http.HttpStatus;
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class ImageResponseMessage {
        private String ImageName;
        private String message;
        private boolean success;
        private HttpStatus status;

    }


