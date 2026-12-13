package com.kodilla.lifecycle;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

import org.jspecify.annotations.Nullable;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;


public class BeanMonitor implements BeanPostProcessor {
	// Logger przypisany do klasy BeanMonitor.
    private static final Logger LOGGER = LoggerFactory.getLogger(BeanMonitor.class);
	
	@Override
	public @Nullable Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
		//System.out.println("Before initialization of bean: " + beanName);
		// Metoda wywoływana automatycznie przez Springa
        // po wykonaniu metod inicjalizacyjnych beana.
		if (bean instanceof LibraryManager) {
            LOGGER.info(
                "Before initialization of bean: {}", beanName);
        }
		return bean;
	}
	
	@Override
	public @Nullable Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
		//System.out.println("After initialization of bean: " + beanName);
		
		if (bean instanceof LibraryManager) {
            LOGGER.info(
                "After initialization of bean: {}", beanName);
        }

		return bean;
	}

}
