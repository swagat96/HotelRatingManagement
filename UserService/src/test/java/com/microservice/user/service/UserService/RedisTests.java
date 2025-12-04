package com.microservice.user.service.UserService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTests {
	
	@Autowired
	private RedisTemplate<String, String> redisTemplate;
	
	@Test
	public void testRedis() {
		//redisTemplate.opsForValue().set("gauri", "swagat");
		Object object = redisTemplate.opsForValue().get("salary");
		System.out.println(object.toString());
	}

}
