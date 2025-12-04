package com.microservice.user.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<ApiErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {
		ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
															.message(ex.getMessage())
														    .success(false)
														    .status(HttpStatus.NOT_FOUND)
															.build();
		
		return new ResponseEntity<>(apiErrorResponse, HttpStatus.NOT_FOUND);
	}
}
