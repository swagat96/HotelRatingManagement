package com.microservice.user.repository.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.microservice.user.entity.Hotel;

@FeignClient(name = "HOTEL-SERVICE")
public interface HotelServiceFiegnClient {

	@GetMapping("/hotel/{hotelId}")
	Hotel getHotels(@PathVariable("hotelId") String hotelId);
	
	@PostMapping("/hotel")
	Hotel createHotel(Hotel hotel);
}
