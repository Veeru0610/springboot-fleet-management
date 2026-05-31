package com.alpha.shiprocket.datatransfer;

public class SaveTruckDto {

	private String name;
	private int number;
	private double capacity;
	private String status;
	
	public SaveTruckDto() {
		super();
	}

	public SaveTruckDto(String name, int number, double capacity, String status) {
		super();
		this.name = name;
		this.number = number;
		this.capacity = capacity;
		this.status = status;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public double getCapacity() {
		return capacity;
	}

	public void setCapacity(double capacity) {
		this.capacity = capacity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "SaveTruckDto [name=" + name + ", number=" + number + ", capacity=" + capacity + ", status=" + status
				+ "]";
	}

	
	
	
}
