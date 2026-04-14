package com.user.service;

import java.util.List;
import java.util.Optional;

import com.user.entity.User;

public interface UserService {

	User saveUser(User user);
	
	List<User> getAllUser();
	
	User getUser(String userId);
}
