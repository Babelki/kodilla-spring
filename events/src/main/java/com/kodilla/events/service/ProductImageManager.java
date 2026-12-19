package com.kodilla.events.service;

import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import com.kodilla.events.event.ProductRegisteredEvent;
// bean - który odbiera zdarzenia typu ProductRegisteredEvent
@Component
public class ProductImageManager implements ApplicationListener<ProductRegisteredEvent> {

	@Override
	public void onApplicationEvent(ProductRegisteredEvent event) {
		System.out.println("Processing image of " + event.getProductName());
	      
		System.out.println("The graphics is: " + event.getOtherData());
		
	}

}
