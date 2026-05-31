package com.alpha.shiprocket.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Carrier {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;
	private String mail;
	private long contact;
	
	public Carrier() {
		super();
	}

	public Carrier(String name, String mail, long contact) {
		super();
		this.name = name;
		this.mail = mail;
		this.contact = contact;
	}

	
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public long getContact() {
		return contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	@Override
	public String toString() {
		return "Carrier [name=" + name + ", mail=" + mail + ", contact=" + contact + "]";
	}
	
	
	
	
	
}
