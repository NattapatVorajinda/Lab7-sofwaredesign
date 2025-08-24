package com.cpsec3.lab7.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
public class Customer {
	@Id
	@GeneratedValue(strategy= GenerationType.AUTO)
	private long id;
	@JsonProperty("customerName")
	private String name;
	@JsonProperty("e_mail")
	private String email;
	public Customer() {
		
	}
	public Customer(String name, String email) {
		this.name=name;
		this.email=email;
	}
	public Customer(long id, String name, String email) {
		this.id=id;
		this.name=name;
		this.email=email;
	}
	public long getId() {
		return id;
	}
	public String getName() {
		return name;
		
	}
	public String getEmail() {
		return this.email;
	}
	public void setId(long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", email=" + email + "]";
	}
	
}
