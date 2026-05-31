package com.alpha.shiprocket.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.shiprocket.datatransfer.ResponseStructure;
import com.alpha.shiprocket.datatransfer.SaveTruckDto;
import com.alpha.shiprocket.entity.Truck;
import com.alpha.shiprocket.exception.TruckAlreadyExists;
import com.alpha.shiprocket.exception.TruckNotFound;
import com.alpha.shiprocket.repository.TruckRepo;

@Service
public class TruckService {

//	------------------- SAVE OPERATIONS ----------------------------

	
	@Autowired
	private TruckRepo truckRepo;

	public ResponseStructure<Truck> saveTruck(SaveTruckDto truckdto) {
		
		Truck truckToBeSaved = new Truck();
		
		truckToBeSaved.setName(truckdto.getName());
		truckToBeSaved.setNumber(truckdto.getNumber());
		truckToBeSaved.setCapacity(truckdto.getCapacity());
		truckToBeSaved.setStatus(truckdto.getStatus());
		
		Truck t = truckRepo.findByNumber(truckToBeSaved.getNumber());
		ResponseStructure<Truck> rs = new ResponseStructure<Truck>();
		if(t == null) {
			Truck savedTruck=truckRepo.save(truckToBeSaved);
			rs.setMessage("Truck Saved");
			rs.setData(savedTruck);
			rs.setStatusCode(200);
		}
		else {
			throw new TruckAlreadyExists();
		}
		return rs;
	}

//	-------------------- FIND OPERATIONS -----------------------

	
	public ResponseStructure<Truck> findTruckByNumber(int number) {
		 
		Truck t = truckRepo.findByNumber(number);
		ResponseStructure<Truck> rs = new ResponseStructure<Truck>();
		if(t != null) {
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Truck Found");
			rs.setData(t);
		}
		else {
			throw new TruckNotFound();
		}
		return rs;
	}

//	-------------------- FIND ALL OPERATIONS -----------------------

	
	public ResponseStructure<List<Truck>> findTrucks() {
		
		List<Truck> tlist = truckRepo.findAll();
		
		if(tlist.size()>0) {
			ResponseStructure<List<Truck>> rs = new ResponseStructure<List<Truck>>();
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Trucks Found");
			rs.setData(tlist);
			return rs;
		}
		else {
			throw new TruckNotFound();
		}
	}
	
//	-------------------- DELETE OPERATIONS -----------------------
	

	public ResponseStructure<Truck> deleteTruckById(int id) {


	 Truck	t = truckRepo.findById(id).orElseThrow(()-> new TruckNotFound());
	 ResponseStructure<Truck> rs = new ResponseStructure<Truck>();
		if(t != null) {
			truckRepo.deleteById(t.getId());
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Truck Deleted");
			rs.setData(t);
		}
		return rs;
	}
	
	
}
