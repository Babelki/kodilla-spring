package com.kodilla.kodillajms.configuration;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.jms.autoconfigure.DefaultJmsListenerContainerFactoryConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.config.JmsListenerContainerFactory;

import jakarta.jms.ConnectionFactory;
/*
 * klasa konfigurująca beana typu JmsListenerContainerFactory
 * służy do powiązania (ang. binding) metody nasłuchującej 
 * z konkretną kolejką na serwerze
 */
@Configuration
public class ReceiverConfiguration {
	
	@Bean
	public JmsListenerContainerFactory jmsFactory(@Qualifier("jmsConnectionFactory") ConnectionFactory connectionFactory,
                                                    DefaultJmsListenerContainerFactoryConfigurer configurer) {
        DefaultJmsListenerContainerFactory factory = new DefaultJmsListenerContainerFactory();
        configurer.configure(factory, connectionFactory);
        return factory;
    }

}
