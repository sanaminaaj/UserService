package com.pro.user.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.user.entity.User;
import com.user.external.RatingClientService;
import com.user.external.services.RatingService;
import com.user.repository.UserRepository;
import com.user.service.impl.UserServiceImpl;


@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
	@Mock
	UserRepository uRepo;
	@InjectMocks
	UserServiceImpl uServiceImpl;
	  @Mock
	  RatingService ratingService;
	@Test
	void myFirstTest() {
		User u=new User();
		u.setEmail("sana@gmail.com");
		u.setName("sana");
		u.setRatings(null);
		u.setUserId("1");
		Mockito.when(uRepo.save(u)).thenReturn(u);
		User u1=uServiceImpl.saveUser(u);
		assertEquals(u.getUserId(),u1.getUserId());
	}
	@Test
	public void getUser() {
        List<User> users = new ArrayList<>();
        User u=new User();
		u.setEmail("sana@gmail.com");
		u.setName("sana");
		u.setRatings(null);
		u.setUserId("1");
		User u1=new User();
		u1.setEmail("sana2@gmail.com");
		u1.setName("sana2");
		u1.setRatings(null);
		u1.setUserId("1");
		users.add(u1);
		users.add(u);
		Mockito.when(uRepo.findAll()).thenReturn(users);
		List<User> user=uServiceImpl.getAllUser();
		assertEquals(2,user.size());
	}
	/*@Test
	public void getUserById() {
		User user = new User("1","sana","[email protected]",null);

	    Optional<User> optionalUser = Optional.of(user);
		when(uRepo.findById("1")).thenReturn(optionalUser);
	    when(ratingService.getRating("1")).thenReturn(new ArrayList<>());

		User u1=uServiceImpl.getUser("1");
		assertEquals("sana",u1.getName());
		
	}*/
}
