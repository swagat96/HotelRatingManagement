package com.microservice.hotel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.hotel.entity.HotelEntity;
import com.microservice.hotel.repository.service.HotelRepositoryService;

@RestController
@RequestMapping("/hotel")
public class HotelController {

	@Autowired
	private HotelRepositoryService hotelRepositoryService;

	@PostMapping
	public ResponseEntity<HotelEntity> saveHotelDetails(@RequestBody HotelEntity hotelEntity) {
		HotelEntity saveHotelDetails = hotelRepositoryService.saveHotelDetails(hotelEntity);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveHotelDetails);
	}

	@GetMapping("/{hotelId}")
	public ResponseEntity<HotelEntity> getHotelById(@PathVariable("hotelId") String hotelId) {
		HotelEntity hotelDetails = hotelRepositoryService.getHotelById(hotelId);
		return ResponseEntity.status(HttpStatus.OK).body(hotelDetails);
	}

	@GetMapping
	public ResponseEntity<List<HotelEntity>> getAllHotelDeatails() {
		List<HotelEntity> allHotels = hotelRepositoryService.getAllHotels();
		return ResponseEntity.status(HttpStatus.OK).body(allHotels);
	}
}
