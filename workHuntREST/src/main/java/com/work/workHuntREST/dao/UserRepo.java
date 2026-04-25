package com.work.workHuntREST.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.work.workHuntREST.model.User;

public interface UserRepo extends JpaRepository<User, Integer>{
	
	User findByUsername(String username);

}
