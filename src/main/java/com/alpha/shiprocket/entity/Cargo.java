package com.alpha.shiprocket.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Cargo {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;
	private String description;
	private double weigth;
	private int count;
	
	public Cargo() {
		super();
	}

	public Cargo(String name, String description, double weigth, int count) {
		super();
		this.name = name;
		this.description = description;
		this.weigth = weigth;
		this.count = count;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getWeigth() {
		return weigth;
	}

	public void setWeigth(double weigth) {
		this.weigth = weigth;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Cargo [id=" + id + ", name=" + name + ", description=" + description + ", weigth=" + weigth + ", count="
				+ count + "]";
	}
	
	
}
