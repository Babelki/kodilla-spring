package com.kodilla.events.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ProductDto {
	private String productName;
	private String otherData;

	@JsonCreator
	public ProductDto(
	        @JsonProperty("productName") String productName,
	        @JsonProperty("otherData") String otherData) {
	    this.productName = productName;
	    this.otherData = otherData;
	}  
	/*
	public ProductDto(String productName, String otherData) {
		this.productName = productName;
	    this.otherData = otherData;
	}
	*/

	public String getProductName() {
		return productName;  
	}
	
	public String getOtherData() {
		return otherData;
	}


}
