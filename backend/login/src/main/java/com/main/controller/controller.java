package com.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.main.model.pojo;
import com.main.service.service;
@RestController
@CrossOrigin
public class controller {
	@Autowired
	service ss;
	
	
	@PostMapping("/insert")
	public pojo insert(@RequestBody pojo e) {
		
		return ss.insert(e);
		
}
	
	@PostMapping("/login")
	public String login(@RequestBody pojo e) {
	    boolean isValid = ss.login(e.getEmail(), e.getPassword());

	    if (isValid) {
	        return "Login successful";
	    } else {
	        return "Invalid email or password";
	    }
	}	
	
	
	
	
}