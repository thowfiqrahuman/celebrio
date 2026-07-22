package com.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.main.model.pp;

import com.main.resporitry.jpadao1;
@Component
public class service1
{
	@Autowired
	 jpadao1 jdd;
		public pp insert(pp th) {
			
			return jdd.save(th);
		}	
		}			
			
			
		

