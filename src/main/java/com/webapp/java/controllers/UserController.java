package com.webapp.java.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.webapp.java.controllers.DTOModels.User;
import com.webapp.java.controllers.Services.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired  
    UserService userService;
	
	@GetMapping(value = "/get-all-users",produces = MediaType.APPLICATION_JSON_VALUE)
	public List<User> getData() {
	  return userService.getAllUsers();
	}
}
