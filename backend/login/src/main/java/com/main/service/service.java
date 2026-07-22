package com.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.main.model.pojo;
import com.main.resporitry.jpadao;
@Component
public class service 
{
@Autowired
 jpadao jd;
	public pojo insert(pojo tt) {
		
		return jd.save(tt);
		
		
		
		
	}
	
	 public boolean login(String email, String password) {
	        pojo user = jd.findByEmail(email);
	        return user != null && user.getPassword().equals(password);

	    }

	
	
	
	
}
