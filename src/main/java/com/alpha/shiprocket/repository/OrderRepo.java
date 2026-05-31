package com.alpha.shiprocket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.shiprocket.entity.Orders;

@Repository
public interface OrderRepo extends JpaRepository<Orders, Integer> {

}
