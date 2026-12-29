package com.kodilla.kodillaconverter.domain;

public class MyCustomDataPersonClass {
	private int id;
	private String name;
	private MyCustomDataAddressClass contact;
	
	public MyCustomDataPersonClass() {}
	public MyCustomDataPersonClass(int id, String name, MyCustomDataAddressClass contact) {
		super();
		this.id = id;
		this.name = name;
		this.contact = contact;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public MyCustomDataAddressClass getContact() {
		return contact;
	}
	public void setContact(MyCustomDataAddressClass contact) {
		this.contact = contact;
	}
	
}
