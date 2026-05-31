package com.alpha.shiprocket.datatransfer;

public class SaveCarrierDto {

	private String name;
	private String mail;
	private long contact;
	
	public SaveCarrierDto() {
		super();
	}

	public SaveCarrierDto(String name, String mail, long contact) {
		super();
		this.name = name;
		this.mail = mail;
		this.contact = contact;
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
		return "SaveCarrierDto [name=" + name + ", mail=" + mail + ", contact=" + contact + "]";
	}
	
	
}
