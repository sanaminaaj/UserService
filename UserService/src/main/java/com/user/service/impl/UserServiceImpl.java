package com.user.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.user.entity.Hotel;
import com.user.entity.Rating;
import com.user.entity.User;
import com.user.exception.ResourceNotFoundException;
import com.user.external.RatingClientService;
import com.user.external.services.HotelService;
import com.user.external.services.RatingService;
import com.user.repository.UserRepository;
import com.user.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository uRepo;

	@Autowired
	private RestTemplate restTemplate;

	@Autowired
	private RatingClientService ratingClientService;
	
	@Autowired
	private HotelService hotelService;

	@Autowired
	private RatingService ratingService;

	private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	@Override
	public User saveUser(User user) {
		// TODO Auto-generated method stub
		String uid = UUID.randomUUID().toString();
		user.setUserId(uid);
		return uRepo.save(user);

	}

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return uRepo.findAll();
	}

	

	@Override
	public User getUser(String userId) {

		User user = uRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

		List<Rating> ratingsOfUser = ratingClientService.getRatings(userId);
		List<Rating> ratingList = ratingsOfUser.stream().map(rating -> {

			if (rating.getHotelId() == null) {
				return rating;
			}

			try {
				Hotel hotel = hotelService.getHotel(rating.getHotelId());
				rating.setHotel(hotel);
			} catch (Exception e) {
				logger.error("Hotel service call failed: {}", e.getMessage());

				Hotel hotel = new Hotel();
				hotel.setAbout("Default hotel");
				hotel.setId("dummy");
				hotel.setLocation("Unknown");
				hotel.setName("Service Unavailable");

				rating.setHotel(hotel);
			}

			return rating;
		}).toList();

		user.setRatings(ratingList);
		return user;
	}

}
