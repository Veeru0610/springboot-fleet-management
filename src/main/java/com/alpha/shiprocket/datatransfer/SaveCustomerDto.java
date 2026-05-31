package com.alpha.shiprocket.datatransfer;

public class SaveCustomerDto {

	private String name;
	private long mobno;
	private int age;
	
	public SaveCustomerDto() {
		super();
	}

	public SaveCustomerDto(String name, long mobno, int age) {
		super();
		this.name = name;
		this.mobno = mobno;
		this.age = age;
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

	@Override
	public String toString() {
		return "SaveCustomerDto [name=" + name + ", mobno=" + mobno + ", age=" + age + "]";
	}
	
	
}
