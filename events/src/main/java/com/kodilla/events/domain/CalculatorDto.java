package com.kodilla.events.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CalculatorDto {
	
	private double a;
	private double b;
	
	@JsonCreator
	public CalculatorDto(@JsonProperty("a") double a, @JsonProperty("b") double b) {
		this.a = a;
		this.b = b;
	}

	public double getA() {
		return a;
	}

	public double getB() {
		return b;
	}

	public double add() {
		return a + b;
	}
	
	public double subtract() {
		return a - b;
	}
	
	public double multiply() {
		return a * b;
	}
	
	public double divide() {
		return a/b;
	}
}
