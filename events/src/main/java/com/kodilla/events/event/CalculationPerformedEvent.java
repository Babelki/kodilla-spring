package com.kodilla.events.event;

import org.springframework.context.ApplicationEvent;

public class CalculationPerformedEvent extends ApplicationEvent {

	private static final long serialVersionUID = -8936453927064496743L;
	private double a;
	private double b;
	private double result;
	private String operation;
	
	public CalculationPerformedEvent(Object source, double a, double b, double result, String operation) {
		super(source);
		this.a = a;
		this.b = b;
		this.result = result;
		this.operation = operation;
	}

	public double getA() {
		return a;
	}

	public double getB() {
		return b;
	}

	public double getResult() {
		return result;
	}

	public String getOperation() {
		return operation;
	}

}
