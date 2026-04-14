package com.user.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;


//entity
@Entity
public class User {

    @Id
    private String userId;
    private String name;
    private String email;
   //not being saved in db, as it is entity we can use @transient, otherwise no need to use @transient for dto
    
    @Transient
    private List<Rating> ratings = new ArrayList<>();

   public User() {
		super();
		// TODO Auto-generated constructor stub
	}
public User(String userId,String name,String email,List<Rating> ratings){
	   this.userId=userId;
	   this.name=name;
	   this.email=email;
	   this.ratings=ratings;
   }
	public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Rating> getRatings() {
        return ratings;
    }

    public void setRatings(List<Rating> ratings) {
        this.ratings = ratings;
    }
}
