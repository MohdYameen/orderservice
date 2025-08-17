package com.learning.orderservice;

public class MyCustomException extends RuntimeException{
    String errorMessage;
    public MyCustomException(String errorMessage){
        this.errorMessage=errorMessage;

    }
}
