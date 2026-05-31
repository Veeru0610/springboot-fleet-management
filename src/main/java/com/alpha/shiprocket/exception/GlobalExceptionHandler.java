package com.alpha.shiprocket.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.shiprocket.datatransfer.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
//	------------------- SAVE OPERATIONS ----------------------------


	@ExceptionHandler(DriverAlreadyExists.class)
	public ResponseStructure<String> handleDriverAlreadyExistsException() {
		
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(404);
		rs.setMessage("Already Driver Exists With Same Contact Number");
		rs.setData(null);
		
		return rs;
		
	}
	
	@ExceptionHandler(TruckAlreadyExists.class)
	public ResponseStructure<String> TruckAlreadyExists() {
		
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(404);
		rs.setMessage("Already Truck Exists With Same Number");
		rs.setData(null);
		
		return rs;
	}
	
	@ExceptionHandler(CarrierAlreadyExists.class)
	public ResponseStructure<String> CarrierAlreadyExists() {
		
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(404);
		rs.setMessage("Already Carrier Exists With Same Contact");
		rs.setData(null);
		
		return rs;
	}
	
	@ExceptionHandler(AddressAlreadyExists.class)
	public ResponseStructure<String> AddressAlreadyExists() {
		
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(404);
		rs.setMessage("Already Address Exists With Same Pincode");
		rs.setData(null);
		
		return rs;
	}
	
	
//	-------------------- FIND OPERATIONS -----------------------

	@ExceptionHandler(DriverNotFound.class)
	public ResponseStructure<String> DriverNotFound() {
		
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(404);
		rs.setMessage("Driver Not Found");
		rs.setData(null);
		
		return rs;
	}
	
	@ExceptionHandler(TruckNotFound.class)
	public ResponseStructure<String> TruckNotFound () {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(404);
		rs.setMessage("Truck Not Found");
		rs.setData(null);
		
		return rs;
	}
	
	@ExceptionHandler(CarrierNotFound.class)
	public ResponseStructure<String> CarrierNotFound() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(404);
		rs.setMessage("Carrier Not Found");
		rs.setData(null);
		
		return rs;
	}
	
	@ExceptionHandler(AddressNotFound.class)
	public ResponseStructure<String> AddressNotFound() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(404);
		rs.setMessage("Address Not Found");
		rs.setData(null);
		
		return rs;
	}
	
	
	@ExceptionHandler(OrderNotFound.class)
	public ResponseStructure<String> OrderNotFound() {
		
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(HttpStatus.ACCEPTED.value());
		rs.setMessage("Order Not Found");
		rs.setData(null);
		
		return rs;
	}
	
	@ExceptionHandler(LoadAndUnLoadAddressMatch.class)
	public ResponseStructure<String> LoadAndUnLoadAddressMatch() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(HttpStatus.CONFLICT.value());
		rs.setMessage("Loading And Unloading Address Should Not Be Same");
		rs.setData(null);
		
		return rs;
	}
	
	@ExceptionHandler(CustomerAlreadyExists.class)
	public ResponseStructure<String> CustomerAlreadyExists() {
		
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Customer Already Exists With Same Mobile Number");
		rs.setData(null);
		
		return rs;
	}
	
	@ExceptionHandler(CustomerNotFound.class)
	public ResponseStructure<String> CustomerNotFound() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Customer Not Found");
		rs.setData(null);
		
		return rs;
	}
	
}
