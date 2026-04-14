package com.user.external;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.user.entity.Rating;
import com.user.external.services.RatingService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class RatingClientService {

    private final RatingService ratingService;
    private final Logger logger = LoggerFactory.getLogger(RatingClientService.class);

    public RatingClientService(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @CircuitBreaker(name = "ratingHotelBreaker", fallbackMethod = "ratingFallback")
    public List<Rating> getRatings(String userId) {
        return ratingService.get(userId);
    }

    public List<Rating> ratingFallback(String userId, Exception ex) {

        logger.error("Fallback executed. Reason: {}", ex.getMessage());

        Rating rating = new Rating();
        rating.setRatingId("fallback-rating-id");
        rating.setUserId(userId);
        rating.setHotelId("fallback-hotel-id");
        rating.setRating(0);
        rating.setFeedback("Rating service unavailable");

        return List.of(rating);
    }
}