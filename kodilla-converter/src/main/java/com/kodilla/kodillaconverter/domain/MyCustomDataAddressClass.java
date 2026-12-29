package com.kodilla.kodillaconverter.domain;

public class MyCustomDataAddressClass {
	
	private String mail;
	private String phone;
	
	public MyCustomDataAddressClass() {}
	
	public MyCustomDataAddressClass(String mail, String phone) {
		super();
		this.mail = mail;
		this.phone = phone;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String telefon) {
		this.phone = telefon;
	}
	
}
