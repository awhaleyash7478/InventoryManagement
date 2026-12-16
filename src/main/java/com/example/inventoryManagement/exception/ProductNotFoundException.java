package com.example.inventoryManagement.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;


public class ProductNotFoundException extends  Exception{
    public ProductNotFoundException(String msg)

    {
        super(msg);
    }
}
