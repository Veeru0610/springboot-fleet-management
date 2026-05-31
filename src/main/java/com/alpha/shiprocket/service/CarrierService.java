package com.alpha.shiprocket.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.shiprocket.datatransfer.ResponseStructure;
import com.alpha.shiprocket.datatransfer.SaveCarrierDto;
import com.alpha.shiprocket.entity.Carrier;
import com.alpha.shiprocket.exception.CarrierAlreadyExists;
import com.alpha.shiprocket.exception.CarrierNotFound;
import com.alpha.shiprocket.repository.CarrierRepo;

@Service

public class CarrierService {

//	------------------- SAVE OPERATIONS ----------------------------
	
	@Autowired
	private CarrierRepo carrierRepo;

	public ResponseStructure<Carrier> saveCarrier(SaveCarrierDto carrierdto) {
		
		Carrier carrierToBeSaved = new Carrier();
		carrierToBeSaved.setName(carrierdto.getName());
		carrierToBeSaved.setContact(carrierdto.getContact());
		carrierToBeSaved.setMail(carrierdto.getMail());
		
		Carrier c = carrierRepo.findByContact(carrierToBeSaved.getContact());
		ResponseStructure<Carrier> rs = new ResponseStructure<Carrier>();
		if(c == null) {
			Carrier savedCarrier = carrierRepo.save(carrierToBeSaved);
			rs.setStatusCode(200);
			rs.setMessage("Carrier Saved");
			rs.setData(savedCarrier);
		}
		else {
			throw new CarrierAlreadyExists();
		}
		return rs;
	}

//	-------------------- FIND OPERATIONS -----------------------
	
	public ResponseStructure<Carrier> findCarrierByContact(long contact) {
		
		Carrier c = carrierRepo.findByContact(contact);
		ResponseStructure<Carrier> rs = new ResponseStructure<Carrier>();
		if(c != null) {
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Carrier Found");
			rs.setData(c);
		}
		else {
			throw new CarrierNotFound();
		}
		return rs;
	}
	
//	-------------------- FIND ALL OPERATIONS -----------------------

	public ResponseStructure<List<Carrier>> findCarriers() {
		
		List<Carrier> clist = carrierRepo.findAll();
		
		if(clist.size()>0) {
			ResponseStructure<List<Carrier>> rs = new ResponseStructure<List<Carrier>>();
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Carriers Found");
			rs.setData(clist);
			return rs;
		}
		else {
			throw new CarrierNotFound();
		}
	}
	
//	-------------------- DELETE OPERATIONS -----------------------


	public ResponseStructure<Carrier> deleteCarrierById(int id) {

		Carrier c = carrierRepo.findById(id).orElseThrow(()-> new CarrierNotFound());
		ResponseStructure<Carrier> rs = new ResponseStructure<Carrier>();
		if(c != null) {
			carrierRepo.deleteById(c.getId());
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Carrier Deleted");
			rs.setData(c);
		}
		return rs;
	}
	
	
	
}
