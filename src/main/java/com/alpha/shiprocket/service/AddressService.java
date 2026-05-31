package com.alpha.shiprocket.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.shiprocket.datatransfer.ResponseStructure;
import com.alpha.shiprocket.datatransfer.SaveAddressDto;
import com.alpha.shiprocket.entity.Address;
import com.alpha.shiprocket.exception.AddressAlreadyExists;
import com.alpha.shiprocket.exception.AddressNotFound;
import com.alpha.shiprocket.repository.AddressRepo;

@Service
public class AddressService {
	
//	------------------- SAVE OPERATIONS ----------------------------

	@Autowired
	private AddressRepo addressRepo;

	public ResponseStructure<Address> saveAddress(SaveAddressDto addressdto) {
		
		Address addressToBeSaved = new Address();
		addressToBeSaved.setCity(addressdto.getCity());
		addressToBeSaved.setPincode(addressdto.getPincode());
		addressToBeSaved.setState(addressdto.getState());
		addressToBeSaved.setStreet(addressdto.getStreet());
		
		
		Address a = addressRepo.findByPincode(addressdto.getPincode());
		ResponseStructure<Address> rs = new ResponseStructure<Address>();
		if(a == null) {
			Address savedAddress = addressRepo.save(addressToBeSaved);
			rs.setStatusCode(200);
			rs.setMessage("Address Saved");
			rs.setData(savedAddress);
		}
		else {
			throw new AddressAlreadyExists();
		}
		return rs;
		
	}
	
//	------------------- FIND OPERATIONS ----------------------------

	public ResponseStructure<Address> findAddressByPincode(int pincode) {

		Address a = addressRepo.findByPincode(pincode);
		ResponseStructure<Address> rs = new ResponseStructure<Address>();
		if(a != null) {
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setData(a);
			rs.setMessage("Address Found");
		}
		else {
			throw new AddressNotFound();
		}
		return rs;
	}

	
//	-------------------- FIND ALL OPERATIONS -----------------------


	public ResponseStructure<List<Address>> findAddresses() {
		
		List<Address> alist = addressRepo.findAll();
		
		if(alist.size()>0) {
			ResponseStructure<List<Address>> rs = new ResponseStructure<List<Address>>();
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Addresses Found");
			rs.setData(alist);
			return rs;
		}
		else {
			throw new AddressNotFound();
		}
	}
	
	
//	-------------------- DELETE OPERATIONS -----------------------

	public ResponseStructure<Address> deleteAddressById(int id) {
		
		Address a = addressRepo.findById(id).orElseThrow(()-> new AddressNotFound());
		ResponseStructure<Address> rs = new ResponseStructure<Address>();
		
		if(a != null) {
			addressRepo.deleteById(a.getId());
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Address With "+a.getId()+" Deleted");
			rs.setData(a);
		}
		return rs;
	}

	
}
