package com.microservice.user.controller;

import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.user.entity.UserEntity;
import com.microservice.user.repository.service.UserService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;
	
	public static final Logger logger = LoggerFactory.getLogger(UserController.class);
	
	int retryCount=1;

	@PostMapping
	public ResponseEntity<UserEntity> save(@RequestBody UserEntity entity) {
		UserEntity saveUser = userService.saveUser(entity);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveUser);
	}

	@GetMapping("/{userId}")
	//@CircuitBreaker(name = "ratingHotelBreaker", fallbackMethod = "ratingHotelFallback")
	//@Retry(name = "ratingHotelService", fallbackMethod = "ratingHotelFallback")
	//@RateLimiter(name = "userRateLimiter", fallbackMethod = "ratingHotelFallback")
	public ResponseEntity<UserEntity> getSingleUser(@PathVariable("userId") String userId) {
		logger.info(">> getSingleUser");
		//logger.info("Retry count is: {} with time: {}", retryCount, new Date());
		//retryCount++;
		UserEntity user = userService.getUser(userId);
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}
	
	public ResponseEntity<UserEntity> ratingHotelFallback(String userId, Exception ex) {
		logger.info("Fallback executed because service is down: {}", ex.getMessage());
		UserEntity user = new UserEntity();
		user.setUserId("12345");
		user.setEmail("dummyemail@gmail.com");
		user.setName("dummy");
		user.setAbout("Dummy user created as Service is down.");
		return new ResponseEntity<>(user, HttpStatus.OK);
	
	}

	@GetMapping
	public ResponseEntity<List<UserEntity>> getAllUsers() {
		List<UserEntity> allUsers = userService.getAllUsers();
		return ResponseEntity.status(HttpStatus.OK).body(allUsers);
	}

}
