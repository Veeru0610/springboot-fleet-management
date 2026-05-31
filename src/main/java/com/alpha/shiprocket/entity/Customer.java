package com.alpha.shiprocket.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;
	@Column(unique = true)
	private long mobno;
	private int age;
	
	@OneToMany(fetch = FetchType.EAGER)
	List<Orders> olist;

	public Customer() {
		super();
	}

	public Customer(String name, long mobno, int age, List<Orders> olist) {
		super();
		this.name = name;
		this.mobno = mobno;
		this.age = age;
		this.olist = olist;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getMobno() {
		return mobno;
	}

	public void setMobno(long mobno) {
		this.mobno = mobno;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public List<Orders> getOlist() {
		return olist;
	}

	public void setOlist(List<Orders> olist) {
		this.olist = olist;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", mobno=" + mobno + ", age=" + age + ", olist=" + olist + "]";
	}
	
	
}
