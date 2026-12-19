package com.kodilla.events.event;

import org.springframework.context.ApplicationEvent;

public class ProductRegisteredEvent extends ApplicationEvent {
	
	private static final long serialVersionUID = 5829840726811900533L;
	private String productName;
	private String otherData;
	
	public ProductRegisteredEvent(Object source, String productName, String otherData) {
		// source - identyfikuje obiekt, który wygenerował zdarzenie
		super(source);
		// dane odczytane z dodawanego produktu 
		this.productName = productName;
		this.otherData = otherData;
	}

	public String getProductName() {
		return productName;
	}

	public String getOtherData() {
		return otherData;
	}
	

	

}
