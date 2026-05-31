package com.alpha.shiprocket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.shiprocket.entity.Truck;

@Repository
public interface TruckRepo extends JpaRepository<Truck, Integer> {

	Truck findByNumber(int number);

}
