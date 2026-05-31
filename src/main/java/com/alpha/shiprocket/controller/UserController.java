package com.alpha.shiprocket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.shiprocket.datatransfer.PlaceOrderDto;
import com.alpha.shiprocket.datatransfer.ResponseStructure;
import com.alpha.shiprocket.datatransfer.SaveCustomerDto;
import com.alpha.shiprocket.entity.Customer;
import com.alpha.shiprocket.entity.Orders;
import com.alpha.shiprocket.service.CustomerService;
import com.alpha.shiprocket.service.OrderService;

@RestController
public class UserController {
	
	@Autowired
	private OrderService orderService;
	
	@Autowired
	private CustomerService customerService;

//	--------------- /CUSTOMER/PLACEOREDR ---------------
	
	@PostMapping("/customer/placeorder")
	public ResponseStructure<Orders> placeOrder(@RequestBody PlaceOrderDto orderdto, @RequestParam long mobno) {
		return orderService.placeOrder(orderdto,mobno);
	}
	
	
//	---------- Save Customer -----------
	
	@PostMapping("/customer/save")
	public ResponseStructure<Customer> saveCustomer(@RequestBody SaveCustomerDto customerDto) {
		return customerService.saveCustomer(customerDto);
	}
	
//	--------- Find Customer --------------
	
	@GetMapping("/customer/find")
	public ResponseStructure<Customer> findCustomer(@RequestParam long mobno) {
		return customerService.findCustomerByMobno(mobno);
	}
	
	
//	---------- Delete Customer ----------
	
	@DeleteMapping("/customer/delete")
	public ResponseStructure<Customer> deleteCustomer(@RequestParam long mobno) {
		return customerService.deleteCustomerByMobno(mobno);
	}
	
	
//	----------- Get All Orders ----------
	
	@GetMapping("/customer/getallorders")
	public ResponseStructure<Customer> getAllOrders(@RequestParam long mobno) {
		
	   return customerService.getAllOrders(mobno);
	}
	
}
