package com.kodilla.bytebuddy;

import java.util.Random;

public class UserGenerator {
	private static final Random random = new Random();
	
	public static String randomText() {
		
	    String[] subjects = {"Ania", "Programista", "Użytkownik"};
	    String[] verbs = {"czyta", "kupuje", "przegląda"};
	    String[] objects = {"książkę", "gazetę", "dokument"};

	    return subjects[random.nextInt(subjects.length)] + " "
	         + verbs[random.nextInt(verbs.length)] + " "
	         + objects[random.nextInt(objects.length)] + ".";
	}

}
