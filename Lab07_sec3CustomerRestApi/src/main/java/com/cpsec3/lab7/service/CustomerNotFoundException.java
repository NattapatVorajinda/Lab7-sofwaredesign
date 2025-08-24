package com.cpsec3.lab7.service;

public class CustomerNotFoundException extends RuntimeException{
	public CustomerNotFoundException(long id) {
		super("Could not find Customer "+ id);
	}

}
