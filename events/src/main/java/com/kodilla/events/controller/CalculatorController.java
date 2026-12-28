package com.kodilla.events.controller;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.kodilla.events.domain.CalculatorDto;
import com.kodilla.events.event.CalculationPerformedEvent;

@RestController
@RequestMapping("/v1/calculator")
public class CalculatorController implements ApplicationEventPublisherAware {
	
	private ApplicationEventPublisher publisher;
	
	/*
	@PostMapping(path = "add")
	public void add(@RequestBody CalculatorDto calculatorDto) {
		double result = calculatorDto.add();
		
		publisher.publishEvent(new CalculationPerformedEvent(
				this, calculatorDto.getA(), calculatorDto.getB(), result, "add"));
	}
	*/
	
	@PostMapping(path = "add")
	public double add(@RequestBody CalculatorDto calculatorDto) {
	    double result = calculatorDto.add();
	    publisher.publishEvent(new CalculationPerformedEvent(
	            this, calculatorDto.getA(), calculatorDto.getB(), result, "add"));
	    return result;
	}
	
	@PostMapping(path = "subtract")
	public double subtract(@RequestBody CalculatorDto calculatorDto) {
		double result = calculatorDto.subtract();
		publisher.publishEvent(new CalculationPerformedEvent(this, calculatorDto.getA(), calculatorDto.getB(), result, "subtract"));
		return result;
	}
	
	@PostMapping(path = "multiply")
	public double multiply(@RequestBody CalculatorDto calculatorDto) {
		double result = calculatorDto.multiply();
		publisher.publishEvent(new CalculationPerformedEvent(this, calculatorDto.getA(), calculatorDto.getB(), result, "multiply"));
		return result;
	}
	
	@PostMapping(path = "divide")
	public double divide(@RequestBody CalculatorDto calculatorDto) {
	    if (calculatorDto.getB() == 0) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST, "Nie można dzielić przez zero");
	    }

	    double result = calculatorDto.divide();
	    publisher.publishEvent(new CalculationPerformedEvent(
	            this, calculatorDto.getA(), calculatorDto.getB(), result, "divide"));
	    return result;
	}

	@Override
	public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
		this.publisher = applicationEventPublisher;
		
	}

}
