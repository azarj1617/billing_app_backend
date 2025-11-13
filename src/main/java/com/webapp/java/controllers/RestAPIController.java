package com.webapp.java.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class RestAPIController {
	
	@GetMapping("/hello/{name}")
	public String hello(@PathVariable String name) {
		return "Welcome "+name;
	}

}
