package com.kodilla.events.service;

import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import com.kodilla.events.event.CalculationPerformedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component
public class CalculatorImageManager implements ApplicationListener<CalculationPerformedEvent> {
	private static final Logger LOGGER =
	        LoggerFactory.getLogger(CalculatorImageManager.class);
	@Override
	public void onApplicationEvent(CalculationPerformedEvent event) {
		/*System.out.println("number a " + event.getA());
		System.out.println("number b " + event.getB());
		System.out.println("operation: " + event.getOperation());
		System.out.println("result " + event.getResult());*/
		LOGGER.info("Wywołano operację {} dla a={} i b={}. Wynik={}",
		        event.getOperation(), event.getA(), event.getB(), event.getResult());
		
	}


}
