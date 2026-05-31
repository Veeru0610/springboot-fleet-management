package com.alpha.shiprocket.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.shiprocket.datatransfer.ResponseStructure;
import com.alpha.shiprocket.datatransfer.SaveDriverDto;
import com.alpha.shiprocket.entity.Carrier;
import com.alpha.shiprocket.entity.Driver;
import com.alpha.shiprocket.entity.Orders;
import com.alpha.shiprocket.entity.Truck;
import com.alpha.shiprocket.exception.CarrierNotFound;
import com.alpha.shiprocket.exception.DriverAlreadyExists;
import com.alpha.shiprocket.exception.DriverNotFound;
import com.alpha.shiprocket.exception.OrderNotFound;
import com.alpha.shiprocket.exception.TruckNotFound;
import com.alpha.shiprocket.repository.CarrierRepo;
import com.alpha.shiprocket.repository.DriverRepo;
import com.alpha.shiprocket.repository.OrderRepo;
import com.alpha.shiprocket.repository.TruckRepo;
@Service
public class DriverService {
	
//	------------------- SAVE OPERATIONS ----------------------------

	
	@Autowired
	DriverRepo driverRepo;
	
	@Autowired
	TruckRepo truckRepo;
	
	@Autowired
	CarrierRepo carrierRepo;
	
	@Autowired
	OrderRepo orderRepo;

	public ResponseStructure<Driver> saveDriver(SaveDriverDto driverdto) {
		
		Driver driverToSave = new Driver();
		driverToSave.setName(driverdto.getName());
		driverToSave.setContact(driverdto.getContact());
		
		Driver d = driverRepo.findByContact(driverToSave.getContact());
		ResponseStructure<Driver> rs = new ResponseStructure<Driver>();
		if(d == null) {
			Driver savedDriver = driverRepo.save(driverToSave);
			rs.setStatusCode(200);
			rs.setMessage("Driver Saved");
			rs.setData(savedDriver);
		}
		else {
			
			throw new DriverAlreadyExists();
		}
		return rs;
	}

	
//	-------------------- FIND OPERATIONS -----------------------

	
	public ResponseStructure<Driver> findDriverByContact(long contact) {
		ResponseStructure<Driver> rs = new ResponseStructure<Driver>();
		Driver d =  driverRepo.findByContact(contact);
		if(d != null) {
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Driver Found");
			rs.setData(d);
		}
		else {
			throw new DriverNotFound();
		}
		return rs;
	}
	
//	-------------------- FIND ALL OPERATIONS -----------------------


	public ResponseStructure<List<Driver>> findDrivers() {
		
		List<Driver> dlist = driverRepo.findAll();
		
		if(dlist.size()>0) {
			ResponseStructure<List<Driver>> rs = new ResponseStructure<List<Driver>>();
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Drivers Found");
			rs.setData(dlist);
			
			return rs;
			
		}
		else {
			throw new DriverNotFound();
		}
	}

//	-------------------- DELETE OPERATIONS -----------------------

	
	public ResponseStructure<Driver> deleteDriverById(int id) {
		
		Driver d =  driverRepo.findById(id).orElseThrow(()-> new DriverNotFound());
		ResponseStructure<Driver> rs = new ResponseStructure<Driver>();
		if(d != null) {
			driverRepo.deleteById(d.getId());
			
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Driver Deleted");
			rs.setData(d);
		}
		return rs;
	}

//	-----------------assign truck and carrier to driver---------------


	public ResponseStructure<Driver> assignToDriver(int idT, int idD, int idC, int idO) {
		
		Truck t = truckRepo.findById(idT).orElseThrow(()-> new TruckNotFound());
		Driver d = driverRepo.findById(idD).orElseThrow(()-> new DriverNotFound());
		Carrier c = carrierRepo.findById(idC).orElseThrow(()-> new CarrierNotFound());
		
		Orders o = orderRepo.findById(idO).orElseThrow(()-> new OrderNotFound());
		
		d.setTruck(t);
		d.setCarrier(c);
		t.setCarrier(c);
		o.setStatus("confirmed");
		
		driverRepo.save(d);
		truckRepo.save(t);
		orderRepo.save(o);
		
		ResponseStructure<Driver> rs = new ResponseStructure<Driver>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Truck and Carrier assigned to Driver");
		rs.setData(d);
		
		return rs;
		
		
	}



	
}
