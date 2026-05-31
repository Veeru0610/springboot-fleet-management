package com.alpha.shiprocket.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.shiprocket.datatransfer.ResponseStructure;
import com.alpha.shiprocket.datatransfer.SaveCustomerDto;
import com.alpha.shiprocket.entity.Customer;
import com.alpha.shiprocket.entity.Orders;
import com.alpha.shiprocket.exception.CustomerAlreadyExists;
import com.alpha.shiprocket.exception.CustomerNotFound;
import com.alpha.shiprocket.repository.CustomerRepo;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepo customerRepo;

//	---------- Save Customer -----------

	public ResponseStructure<Customer> saveCustomer(SaveCustomerDto customerDto) {

		Customer customerToBeSaved = new Customer();
		customerToBeSaved.setName(customerDto.getName());
		customerToBeSaved.setMobno(customerDto.getMobno());
		customerToBeSaved.setAge(customerDto.getAge());

		ResponseStructure<Customer> rs = new ResponseStructure<Customer>();

		Customer savedCustomer = customerRepo.save(customerToBeSaved);
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setData(savedCustomer);
		rs.setMessage("Customer Saved");

		return rs;
	}

//	--------- Find Customer --------------

	public ResponseStructure<Customer> findCustomerByMobno(long mobno) {

		Customer c = customerRepo.findByMobno(mobno).orElseThrow(() -> new CustomerNotFound());
		ResponseStructure<Customer> rs = new ResponseStructure<Customer>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Customer Found");
		rs.setData(c);
		return rs;
	}

//	---------- Delete Customer ----------

	public ResponseStructure<Customer> deleteCustomerByMobno(long mobno) {

		Customer c = customerRepo.findByMobno(mobno).orElseThrow(() -> new CustomerNotFound());
		ResponseStructure<Customer> rs = new ResponseStructure<Customer>();
		customerRepo.deleteById(c.getId());
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Customer Deleted");
		rs.setData(c);
		return rs;

	}

//	----------- Get All Orders ----------

	
	public ResponseStructure<Customer> getAllOrders(long mobno) {
		
		Customer c = customerRepo.findByMobno(mobno).orElseThrow(()-> new CustomerNotFound());
		
	    ResponseStructure<Customer> rs = new ResponseStructure<Customer>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("All Orders");
	    rs.setData(c);
	    
	    return rs;
		
	}

}
