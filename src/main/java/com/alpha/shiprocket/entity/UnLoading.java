package com.alpha.shiprocket.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class UnLoading {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String date;
	private String time;
	@ManyToOne
	private Address address;
	
	public UnLoading() {
		super();
	}

	public UnLoading(String date, String time, Address address) {
		super();
		this.date = date;
		this.time = time;
		this.address = address;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return "UnLoading [id=" + id + ", date=" + date + ", time=" + time + ", address=" + address + "]";
	}
	
	
	
}
