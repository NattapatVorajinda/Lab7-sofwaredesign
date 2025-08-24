package com.cpsec3.lab7.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cpsec3.lab7.service.CustomerService;
import com.cpsec3.lab7.model.*;
@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {
	@Autowired
	private CustomerService custService;
	@GetMapping
	public ResponseEntity<List<Customer>> getCustomerList(){
		List<Customer> customers = custService.getAllCustomers();
		return new ResponseEntity<>(customers, HttpStatus.OK);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Customer> getCustomer(@PathVariable long id){
		Customer customer = custService.getCustomerById(id);
		return new ResponseEntity<>(customer, HttpStatus.OK);
	}
	@PostMapping
	public Customer addCustomer(@RequestBody Customer newCust) {
		Customer cust = custService.addCustomer(newCust);
		return cust;
	}
	@PutMapping("/{id}")
	public Customer updateCustomer(@PathVariable long id, @RequestBody Customer newCust) {
		Customer cust = custService.updateCustomer(id, newCust);
		return cust;
	}
}
