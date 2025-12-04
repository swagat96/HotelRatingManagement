package com.microservice.user.service.UserService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.microservice.user.entity.Hotel;
import com.microservice.user.repository.service.HotelServiceFiegnClient;

@SpringBootTest
class UserServiceApplicationTests {

	@Autowired
	private HotelServiceFiegnClient hotelServiceFiegnClient;

	@Test
	void createHotel() {
		Hotel hotel = Hotel.builder().location("Delhi").name("The Lalit").about("This is a 5 Star Hotel").build();
		Hotel createdHotel = hotelServiceFiegnClient.createHotel(hotel);
		System.out.println("Newly created Hotel is " + createdHotel);
	}

}
