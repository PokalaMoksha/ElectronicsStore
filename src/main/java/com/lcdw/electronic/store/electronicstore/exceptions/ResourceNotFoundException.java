package com.lcdw.electronic.store.electronicstore.exceptions;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException() {
        super("Resource not found");
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
