package com.user.external.services;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.user.entity.Rating;


@FeignClient(name="RATING-SERVICE")
public interface RatingService {

	@GetMapping("/rating/users/{userId}")
	List<Rating> get(@PathVariable("userId") String userId);
}
