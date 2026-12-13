package com.kodilla.lifecycle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class BeanLifecycleApplication {

	public static void main(String[] args) {
		// Spring Boot uruchamia własny kontekst na podstawie podanej klasy i argumentów.
		SpringApplication.run(BeanLifecycleApplication.class, args);
		/* Tworzymy osobny, jeszcze nieaktywny kontener Springa.*/
		//AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
		/* Wskazujemy klasę konfiguracyjną. Jej metoda @Bean definiuje bean libManager.*/
		//context.register(AppConfiguration.class);
		/* Uruchamiamy kontener. Spring przetwarza konfigurację i tworzy bean libManager.
		   Podczas inicjalizacji Spring wywołuje jego metodę setBeanName z interfejsu
		   BeanNameAware. W tym ćwiczeniu metoda wypisuje nazwę beana w konsoli.*/
		//context.refresh();
		
		/* Pobieramy po typie gotową instancję LibraryManager zarządzaną przez ten kontener.*/
		//LibraryManager mamager = context.getBean(LibraryManager.class);
		/* Zamykamy ręczny kontener. Spring wywoła zarejestrowane metody niszczenia
		   beanów, jeśli są zdefiniowane. Kontekst utworzony przez Spring Boot jest osobny.*/
		//System.out.println("Context and beans are set up and ready to work");
		//context.close();
		
	}

}
