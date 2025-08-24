package com.cpsec3.lab7.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cpsec3.lab7.repository.CustomerRepository;
import com.cpsec3.lab7.model.*;
@Service
public class CustomerService {
	@Autowired
	 private CustomerRepository custRepo;
	  
	public List<Customer> getAllCustomers(){
		List<Customer> customers = (List<Customer>) custRepo.findAll();
		return customers;
	}
	
	public Customer getCustomerById(long id) {
		return  custRepo.findById(id).orElseThrow(()->new CustomerNotFoundException(id));
	}
	public void save(Customer cust) {
		custRepo.save(cust);
		
	}
	public Customer addCustomer(Customer cust) {
		Customer c = custRepo.save(cust);
		return c;
	}
	public Customer updateCustomer(long id, Customer newCust) {
		Customer cust = custRepo.findById(id).get();
		if(cust != null) {
			cust.setName(newCust.getName());
			cust.setEmail(newCust.getEmail());
	}
		return cust;
	}
	public void deleteCustomerById(long id) {
		Customer cust=custRepo.findById(id).orElseThrow( ()->new CustomerNotFoundException(id));
		custRepo.delete(cust);	
	}
}
