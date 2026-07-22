package com.main.model;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Component
@Entity(name="rahu")
public class pp
{
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;
	 @Column(name="name")
private String name;
	 @Column(name="email")
private String email;
	 @Column(name="mobileno")
private long mobileno;
	 @Column(name="thedi")
private LocalDate thedi;
	 @Column(name="venue")
private String venue;
	 @Column(name="category")
private String category;
	 @Column(name="additionalnotes")
private String additionalnotes;





public pp(String name, String email, long mobileno, LocalDate thedi, String venue, String category,
		String additionalnotes) {
	super();
	this.name = name;
	this.email = email;
	this.mobileno = mobileno;
	this.thedi = thedi;
	this.venue = venue;
	this.category = category;
	this.additionalnotes = additionalnotes;
}
public pp() {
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
public long getMobileno() {
	return mobileno;
}
public void setMobileno(long mobileno) {
	this.mobileno = mobileno;
}
public LocalDate getThedi() {
	return thedi;
}
public void setThedi(LocalDate thedi) {
	this.thedi = thedi;
}
public String getVenue() {
	return venue;
}
public void setVenue(String venue) {
	this.venue = venue;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public String getAdditionalnotes() {
	return additionalnotes;
}
public void setAdditionalnotes(String additionalnotes) {
	this.additionalnotes = additionalnotes;
}

	
	
	
	
}
