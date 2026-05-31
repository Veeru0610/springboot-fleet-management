package com.alpha.shiprocket.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.shiprocket.datatransfer.PlaceOrderDto;
import com.alpha.shiprocket.datatransfer.ResponseStructure;
import com.alpha.shiprocket.entity.Address;
import com.alpha.shiprocket.entity.Cargo;
import com.alpha.shiprocket.entity.Customer;
import com.alpha.shiprocket.entity.Loading;
import com.alpha.shiprocket.entity.Orders;
import com.alpha.shiprocket.entity.UnLoading;
import com.alpha.shiprocket.exception.AddressNotFound;
import com.alpha.shiprocket.exception.CustomerNotFound;
import com.alpha.shiprocket.exception.LoadAndUnLoadAddressMatch;
import com.alpha.shiprocket.exception.OrderNotFound;
import com.alpha.shiprocket.repository.AddressRepo;
import com.alpha.shiprocket.repository.CustomerRepo;
import com.alpha.shiprocket.repository.OrderRepo;

@Service
public class OrderService {

	@Autowired
	private OrderRepo orderRepo;
	
	@Autowired
	private AddressRepo addressRepo;
	
	@Autowired
	private CustomerRepo customerRepo;
	
//	--------------- /CUSTOMER/PLACEOREDR ---------------

	
	public ResponseStructure<Orders> placeOrder(PlaceOrderDto orderdto, long mobno) {
			
		Customer customer = customerRepo.findByMobno(mobno).orElseThrow(()-> new CustomerNotFound());
		ResponseStructure<Orders> rs = new ResponseStructure<Orders>();
		
			Orders order = new Orders();
			order.setOrderdate(LocalDate.now().toString());
			
			Cargo c = new Cargo();
			c.setName(orderdto.getCargoName());
			c.setDescription(orderdto.getCargoDescription());
			c.setWeigth(orderdto.getCargoWeight());
			c.setCount(orderdto.getCargoCount());
			
			order.setCargo(c);
			
			Address loading = addressRepo.findById(orderdto.getLoadingAddressId()).orElseThrow(()-> new AddressNotFound());
			Loading load = new Loading();
			load.setAddress(loading);
			
			Address unLoading = addressRepo.findById(orderdto.getUnLoadingAddressId()).orElseThrow(()-> new AddressNotFound());
			UnLoading unLoad = new UnLoading();
			unLoad.setAddress(unLoading);
		
			if(load.getAddress().getId() != unLoad.getAddress().getId()) {
				order.setLoading(load);
				order.setUnloading(unLoad);
			}
			else {
				throw new LoadAndUnLoadAddressMatch();
			}
			
			double cost = 0;
			cost = orderdto.getCargoWeight()*orderdto.getCargoCount()*10;
			order.setCost(cost);

			customer.getOlist().add(order);
			orderRepo.save(order);
			
			
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Order Saved");
			rs.setData(order);
			
			
		
		
		
		return rs;
		
		
	}
	
//	-------------------- FIND ALL OPERATIONS -----------------------

	public ResponseStructure<List<Orders>> findOrders() {

		List<Orders> olist = orderRepo.findAll();
		ResponseStructure<List<Orders>> rs = new ResponseStructure<List<Orders>>();

		if(olist.size() > 0) {
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Orders Found");
			rs.setData(olist);
		}
		else {
			throw new OrderNotFound();
		}
		
		return rs;
		
	}
	
//	------------- Update Order Set Date Time Status(Loading) ----------------


	public ResponseStructure<Orders> update(int id) {
		
		Orders o = orderRepo.findById(id).orElseThrow(()-> new OrderNotFound());
		o.getLoading().setDate(LocalDate.now().toString());
		o.getLoading().setTime(LocalTime.now().toString());
		o.setStatus("On the way");
		
		orderRepo.save(o);
		
		ResponseStructure<Orders> rs = new ResponseStructure<Orders>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Order Updated");
		rs.setData(o);
		
		return rs;
		
		
		
		
	}
	
//	------------- Update Order Set Date Time Status(Un Loading) ----------------


	public ResponseStructure<Orders> updateUnload(int id) {
		
		Orders o = orderRepo.findById(id).orElseThrow(()-> new OrderNotFound());
		o.getUnloading().setDate(LocalDate.now().toString());
		o.getUnloading().setTime(LocalTime.now().toString());
		o.setStatus("On the way");
		
		orderRepo.save(o);
		
		ResponseStructure<Orders> rs = new ResponseStructure<Orders>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Order Updated");
		rs.setData(o);
		
		return rs;
	
	}

	


}
