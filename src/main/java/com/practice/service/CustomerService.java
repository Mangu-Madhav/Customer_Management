package com.practice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.model.Customer;
import com.practice.repo.CustomerRepository;

@Service
public class CustomerService {
	
	@Autowired
	CustomerRepository customerRepository;
	
	public Customer addCustomer(Customer customer)
	{
		return customerRepository.save(customer);
	}
	
	public List<Customer> getAllCustomers()
	{
		return customerRepository.findAll();
	}
	
	public Customer getCustomer(int custId)
	{
		return customerRepository.findById(custId).get();
	}
	
	public Customer updateCustomer(Customer customer)
	{
		Customer old_cust = customerRepository.findById(customer.getCustId()).get();
		old_cust.setCustName(customer.getCustName());
		old_cust.setCustAddress(customer.getCustAddress());
		return customerRepository.save(old_cust);
	}
	
	
	public String deleteCustomer(int custId)
	{
		Customer customer = customerRepository.findById(custId).get();
		
		customerRepository.delete(customer);
		
		return "Record Deleted";
	}
}
