package com.tttn.restful.exception;

public class EmployeeResourceNotFoundException extends RuntimeException{

    public EmployeeResourceNotFoundException(String message){
        super(message);
    }
}
