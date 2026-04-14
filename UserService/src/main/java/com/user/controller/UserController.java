package com.user.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.user.entity.Rating;
import com.user.entity.User;
import com.user.service.UserService;
import com.user.service.impl.UserServiceImpl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
	
	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user){
		userService.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(user);
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<User> getUser(@PathVariable String userId){
		User u=userService.getUser(userId);
		//http://localhost:8083/rating/users/819d82ec-066c-475b-96bb-8230c2c21e85
		
		return ResponseEntity.ok(u);
	}
	public ResponseEntity<User> ratingHotelFallback(String userId,Exception ex){
		logger.info("Fallback is executed because service is down"+ex.getMessage());
		logger.error("Fallback triggered due to: ", ex);
		Rating rating1 = new Rating();
		rating1.setRatingId("r1");
		rating1.setUserId("12");
		rating1.setHotelId("h1");
		rating1.setRating(5);
		rating1.setFeedback("Excellent service");

		Rating rating2 = new Rating();
		rating2.setRatingId("r2");
		rating2.setUserId("12");
		rating2.setHotelId("h2");
		rating2.setRating(4);
		rating2.setFeedback("Very good stay");
		ArrayList<Rating> ratingList = new ArrayList<>();
		ratingList.add(rating1);
		ratingList.add(rating2);
		User user = new User("12", "dummy", "dummy@gmail.com", ratingList);

		return new ResponseEntity<>(user, HttpStatus.OK);
	}
	@GetMapping()
	public ResponseEntity<List<User>> getUsers(){
		List<User> u=userService.getAllUser();
		return ResponseEntity.ok(u);
	}
}
