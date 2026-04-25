package com.work.workHuntREST;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.work.workHuntREST.model.User;
import com.work.workHuntREST.service.UserService;


@RestController
public class UserController {
	
	@Autowired
	private UserService service;
	
	@PostMapping("register")
	public User register(@RequestBody User user)
	{
		return service.saveUser(user);
	}

}
