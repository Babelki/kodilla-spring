package com.kodilla.kodillaconverter.controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

import com.kodilla.kodillaconverter.domain.MyCustomAtClass;
import com.kodilla.kodillaconverter.domain.MyCustomDataAddressClass;
import com.kodilla.kodillaconverter.domain.MyCustomDataPersonClass;

public class MyCustomSemicolonConvert implements HttpMessageConverter<Object> {

	@Override
	public boolean canRead(Class<?> clazz, @Nullable MediaType mediaType) {
		return clazz.getName().equals("com.kodilla.kodillaconverter.domain.MyCustomDataPersonClass") &&  
				mediaType.getSubtype().equals("plain") && mediaType.getType().equals("text");
	}

	@Override
	public boolean canWrite(Class<?> clazz, @Nullable MediaType mediaType) {
		return clazz.getName().equals("com.kodilla.kodillaconverter.domain.MyCustomDataPersonClass") &&  
				mediaType.getSubtype().equals("plain") && mediaType.getType().equals("text");
	}

	@Override
	public List<MediaType> getSupportedMediaTypes() {
		return List.of(MediaType.ALL);
	}
/*
id:1;
name:Anna;
contact:[
    mail:anna@example.com;
    phone:123456789
]
*/
	@Override
	public Object read(Class<? extends Object> clazz, HttpInputMessage inputMessage)
			throws IOException, HttpMessageNotReadableException {

	    String text = new String(
	        inputMessage.getBody().readAllBytes(),
	        StandardCharsets.UTF_8
	    );

	    return parsePerson(text);
	}
	private MyCustomDataPersonClass parsePerson(String text) {
		MyCustomDataPersonClass person = new MyCustomDataPersonClass();
	    for (String node : text.trim().split(";", 3)) {
	    	addValuePerson(person, node.trim().split(":", 2));
	    }

	    return person;
	}

	private void addValuePerson(MyCustomDataPersonClass person, String[] elem) {
		String key = elem[0].trim();
		String value = elem[1].trim();

		switch (key) {
			case "id" :
				person.setId(Integer.parseInt(value));
				break;
			case "name" :
				person.setName(value);
				break;
			case "contact" :
				person.setContact(parseAddress(value));
				break;
			default :
				break;
		}
	}


	private MyCustomDataAddressClass parseAddress(String val) {
		MyCustomDataAddressClass address = new MyCustomDataAddressClass();
		int start = val.indexOf("[");
		int end = val.indexOf("]");
		String content = val.substring(start + 1, end);
		for (String node : content.trim().split(";")) {
	        addValueAddress(address, node.trim().split(":", 2));
	    }
		return address;
	}

	private void addValueAddress(MyCustomDataAddressClass address, String[] elem) {
		String key = elem[0].trim();
		String value = elem[1].trim();
		
		switch (key) {
        	case "mail" -> address.setMail(value);
        	case "phone" -> address.setPhone(value);
		}
	}

	@Override
	public void write(Object t, @Nullable MediaType contentType, HttpOutputMessage outputMessage)
			throws IOException, HttpMessageNotWritableException {
		
	}

}
