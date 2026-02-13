package com.tttn.restful.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;


class Error{
    public LocalDateTime timestamp;
    public String message;


    public Error(String message){
        this.timestamp = LocalDateTime.now();
        this.message = message;

    }
}

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeResourceNotFoundException.class)
    public ResponseEntity<Object> handleEmployeeResourceNotFoundException(EmployeeResourceNotFoundException err){
        Error error = new Error(err.getMessage());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException err){
        Error error = new Error(err.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

}
