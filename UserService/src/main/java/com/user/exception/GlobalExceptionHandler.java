package com.user.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.user.service.payload.ApiResponse;

import lombok.Builder;

@ControllerAdvice

public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {

    	ApiResponse response =
    	        new ApiResponse(ex.getMessage(), false, HttpStatus.NOT_FOUND);


        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
}
