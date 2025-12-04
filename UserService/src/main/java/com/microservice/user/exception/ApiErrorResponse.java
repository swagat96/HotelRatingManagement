package com.microservice.user.exception;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiErrorResponse {
	private String message;
	private boolean success;
	private HttpStatus status;
}
