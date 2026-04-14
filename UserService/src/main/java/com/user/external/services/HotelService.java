package com.user.external.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.user.entity.Hotel;
@FeignClient(name="HOTEL-SERVICE", url="http://localhost:8082")
public interface HotelService {

    @GetMapping("/hotel/{id}")
    Hotel getHotel(@PathVariable("id") String id);
    
    
}

