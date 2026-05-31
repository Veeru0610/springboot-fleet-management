package com.alpha.shiprocket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.shiprocket.entity.Carrier;
@Repository
public interface CarrierRepo extends JpaRepository<Carrier, Integer> {

	Carrier findByContact(long contact);

	

	

}
