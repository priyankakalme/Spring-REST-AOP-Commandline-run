package com.tcs.boot.restapi.Handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value={IllegalArgumentException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, MyErrorResponse>> handleHandler(IllegalArgumentException ex){

        MyErrorResponse response= new MyErrorResponse();
        response.setErrorCode("400");
        response.setMessage(ex.getMessage());
        response.setTime(new Date());

        Map<String, MyErrorResponse> errorMap= new HashMap<>();
        errorMap.put("error",response);
        return  ResponseEntity.status(400).body(errorMap);
    }

    @ExceptionHandler(value={Exception.class})
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<Map<String,MyErrorResponse>> handleGenricHandler(Exception ex){

        MyErrorResponse response= new MyErrorResponse();
        response.setErrorCode("400");
        response.setMessage(ex.getMessage());
        response.setTime(new Date());

        Map<String, MyErrorResponse> errorMap= new HashMap<>();
        errorMap.put("error",response);
        return  ResponseEntity.status(500).body(errorMap);
    }
}
