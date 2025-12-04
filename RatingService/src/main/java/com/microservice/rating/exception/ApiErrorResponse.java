package com.microservice.rating.exception;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiErrorResponse {

	private String errorMessage;
	private HttpStatus status;
	private boolean isSuccess;
}
