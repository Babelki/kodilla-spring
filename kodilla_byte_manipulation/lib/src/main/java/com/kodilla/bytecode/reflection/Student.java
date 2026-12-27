package com.kodilla.bytecode.reflection;

import java.util.Random;

public class Student {
	private String indexNumber;
	
	
	public Student(int length) {
	    this.indexNumber = generateIndexNumber(length);
	}

	private String generateIndexNumber(int length) {
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		Random random = new Random();
		StringBuilder result = new StringBuilder();
		for(int i=0; i<length;i++) {
			char randomChar = characters.charAt(random.nextInt(characters.length()));
			result.append(randomChar);	
		}
		return result.toString();
	}
	
	public String getIndexNumber() {
		return indexNumber;
	}
	
	

}
