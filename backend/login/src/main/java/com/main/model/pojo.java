package com.main.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Component
@Entity(name="log")
public class pojo
{
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;
	@Column(name="email")
	private String email;
	@Column (name="password")
	private String password;
	@Column(name="name")
	private String name;
	@Column(name="mobile")
	private long mobile;
	
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public long getMobile() {
		return mobile;
	}


	public void setMobile(long mobile) {
		this.mobile = mobile;
	}


	public pojo() {
		
	}
	
	
	


	public pojo(String email, String password, String name, long mobile) {
		super();
		this.email = email;
		this.password = password;
		this.name = name;
		this.mobile = mobile;
	}


	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

}
