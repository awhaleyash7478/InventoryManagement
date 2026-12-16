package com.example.inventoryManagement.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IdNotFoundException.class)
    public String idNotFoundException()
    {
        return "Id not found";
    }
    @ExceptionHandler(ProductNotFoundException.class)
    public String productNotFoundException()
    {
        return "product not found";
    }
}
