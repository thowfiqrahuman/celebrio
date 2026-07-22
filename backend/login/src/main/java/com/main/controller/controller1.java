package com.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.main.model.pp;

import com.main.service.service1;
@RestController
@CrossOrigin
public class controller1 {
	@Autowired
	service1 sss;
	
	
	@PostMapping("/inst")
	public pp inst(@RequestBody pp e) {
		
		return sss.insert(e);
		
}

}
