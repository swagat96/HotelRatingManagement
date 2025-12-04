package com.microservice.user.entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Hotel {
	
	private String id;
	private String name;
	private String location;
	private String about;
}
