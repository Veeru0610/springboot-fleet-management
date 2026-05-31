package com.alpha.shiprocket.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.shiprocket.datatransfer.PlaceOrderDto;
import com.alpha.shiprocket.datatransfer.ResponseStructure;
import com.alpha.shiprocket.datatransfer.SaveAddressDto;
import com.alpha.shiprocket.datatransfer.SaveCarrierDto;
import com.alpha.shiprocket.datatransfer.SaveDriverDto;
import com.alpha.shiprocket.datatransfer.SaveTruckDto;
import com.alpha.shiprocket.entity.Address;
import com.alpha.shiprocket.entity.Carrier;
import com.alpha.shiprocket.entity.Driver;
import com.alpha.shiprocket.entity.Orders;
import com.alpha.shiprocket.entity.Truck;
import com.alpha.shiprocket.service.AddressService;
import com.alpha.shiprocket.service.CarrierService;
import com.alpha.shiprocket.service.DriverService;
import com.alpha.shiprocket.service.OrderService;
import com.alpha.shiprocket.service.TruckService;

@RestController
public class AdminController {
	
	@Autowired
	private DriverService driverService;

	@Autowired
	private TruckService truckService;
	
	@Autowired
	private CarrierService carrierService;
	
	@Autowired
	private AddressService addressService;
	
	@Autowired
	private OrderService orderService;
	
	
	
//	------------------- SAVE OPERATIONS ----------------------------
	
	
	@PostMapping("/admin/save/driver")
	public ResponseStructure<Driver> saveDriver(@RequestBody SaveDriverDto driverdto) {
		return driverService.saveDriver(driverdto);
	}
	
	@PostMapping("/admin/save/truck")
	public ResponseStructure<Truck> saveTruck(@RequestBody SaveTruckDto truckdto) {
		return truckService.saveTruck(truckdto);
	}
	
	@PostMapping("/admin/save/carrier")
	public ResponseStructure<Carrier> saveCarrier(@RequestBody SaveCarrierDto carrierdto) {
		return carrierService.saveCarrier(carrierdto);
	}

	@PostMapping("/admin/save/address")
	public ResponseStructure<Address> saveAddress(@RequestBody SaveAddressDto addressdto) {
	    return addressService.saveAddress(addressdto);	
	}
	
	
//	-------------------- FIND OPERATIONS -----------------------
	
	@GetMapping("/admin/find/driver")
	public ResponseStructure<Driver> findDriver(@RequestParam long contact) {
		return driverService.findDriverByContact(contact);
	}
	
	@GetMapping("/admin/find/truck")
	public ResponseStructure<Truck> findTruck(@RequestParam int number) {
		return truckService.findTruckByNumber(number);
	}
	
	@GetMapping("/admin/find/carrier")
	public ResponseStructure<Carrier> findCarrier(@RequestParam long contact) {
		return carrierService.findCarrierByContact(contact);
	}
	
	@GetMapping("/admin/find/address")
	public ResponseStructure<Address> findAddress(@RequestParam int pincode) {
		return addressService.findAddressByPincode(pincode);
	}
	
//	-------------------- FIND ALL OPERATIONS -----------------------

	@GetMapping("/admin/find/all/drivers")
	public ResponseStructure<List<Driver>> findAllDriver() {
		return driverService.findDrivers();
	}
	
	@GetMapping("/admin/find/all/trucks")
	public ResponseStructure<List<Truck>> findAllTrucks() {
		return truckService.findTrucks();
	}
	
	@GetMapping("/admin/find/all/carriers")
	public ResponseStructure<List<Carrier>> findCarriers() {
		return carrierService.findCarriers();
	}
	
	@GetMapping("/admin/find/all/addresses")
	public ResponseStructure<List<Address>> findAddresses() {
		return addressService.findAddresses();
	}
	
	@GetMapping("/admin/find/all/orders")
	public ResponseStructure<List<Orders>> findOrders() {
		return orderService.findOrders();
	}
	
//	-------------------- DELETE OPERATIONS -----------------------

	@DeleteMapping("/admin/delete/driver")
	public ResponseStructure<Driver> deleteDriver(@RequestParam int id) {
		 return driverService.deleteDriverById(id);
	}
	
	@DeleteMapping("/admin/delete/truck")
	public ResponseStructure<Truck> deleteTruck(@RequestParam int id) {
	   return truckService.deleteTruckById(id);
	}
	
	@DeleteMapping("/admin/delete/carrier")
	public ResponseStructure<Carrier> deleteCarrier(@RequestParam int id) {
		return carrierService.deleteCarrierById(id);
	}
	
	@DeleteMapping("/admin/delete/address")
	public ResponseStructure<Address> deleteAddress(@RequestParam int id) {
		return addressService.deleteAddressById(id);
	}
	
//	-----------------assign truck and carrier to driver---------------
	
	@PatchMapping("/admin/assigntruckandcarriertodriver")
	public ResponseStructure<Driver> AssignTruckAndCarrierToDriver(@RequestParam int idT,@RequestParam int idC,@RequestParam int idD, @RequestParam int idO) {
		return driverService.assignToDriver(idT,idD,idC,idO);
	}
	
//	------------- Update Order Set Date Time Status(Loading) ----------------
	
	 @PatchMapping("/admin/update/order/updateloading")
	public ResponseStructure<Orders> updateDateTimeStatusLoading(@RequestParam int id) {
		return orderService.update(id);
	}
	
//	------------- Update Order Set Date Time Status( UnLoading) ----------------

	@PatchMapping("/admin/update/order/updateunloading")
	public ResponseStructure<Orders> updateDateTimeStatusUnLoading(@RequestParam int id) {
		return orderService.updateUnload(id);
	}
}
