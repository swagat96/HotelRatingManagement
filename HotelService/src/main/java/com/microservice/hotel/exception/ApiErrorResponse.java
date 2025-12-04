package com.microservice.hotel.exception;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiErrorResponse {

	private String errorMessage;
	private HttpStatus httpStatus;
	private boolean isSuccess;
}
