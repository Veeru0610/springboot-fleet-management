package com.alpha.shiprocket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.shiprocket.entity.Driver;

@Repository
public interface DriverRepo extends JpaRepository<Driver, Integer>{

	

	Driver findByContact(long contact);
}
