package com.alpha.shiprocket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.shiprocket.entity.Address;

@Repository
public interface AddressRepo extends JpaRepository<Address, Integer> {

	Address findByStreet(String street);

	Address findByPincode(int pincode);

}
