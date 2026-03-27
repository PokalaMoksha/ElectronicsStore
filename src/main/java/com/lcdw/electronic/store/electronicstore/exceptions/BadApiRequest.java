package com.lcdw.electronic.store.electronicstore.exceptions;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BadApiRequest extends RuntimeException{
    public BadApiRequest(String message) {
        super(message);
    }

    public BadApiRequest() {
        super("Bad Request!!!");
    }
}
