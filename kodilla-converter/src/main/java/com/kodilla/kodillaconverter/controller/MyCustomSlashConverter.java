package com.kodilla.kodillaconverter.controller;

import com.kodilla.kodillaconverter.domain.MyCustomClass;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

public class MyCustomSlashConverter implements HttpMessageConverter<Object> {

	@Override
	public boolean canRead(Class<?> clazz, @Nullable MediaType mediaType) {
		return clazz.getName().equals("com.kodilla.kodillaconverter.domain.MyCustomClass") &&  
				mediaType.getSubtype().equals("plain") && mediaType.getType().equals("text");

	}

	@Override
	public boolean canWrite(Class<?> clazz, @Nullable MediaType mediaType) {
		return clazz.getName().equals("com.kodilla.kodillaconverter.domain.MyCustomClass") &&  
				mediaType.getSubtype().equals("plain") && mediaType.getType().equals("text");

	}

	@Override
	public List<MediaType> getSupportedMediaTypes() {
		return List.of(MediaType.ALL);
	}

	@Override
	public Object read(Class<? extends Object> clazz, HttpInputMessage inputMessage)
			throws IOException, HttpMessageNotReadableException {
		
		StringBuilder builder = new StringBuilder();

		try (Reader reader = new BufferedReader(new InputStreamReader(inputMessage.getBody(), //
				StandardCharsets.UTF_8))) {
			int c;
			while ((c = reader.read()) != -1) {
				builder.append((char) c); 
			}  
		}
		   
		String[] fields = builder.toString().split("/");
		return new MyCustomClass(fields[0], fields[1], fields[2]);
	}

	@Override
	public void write(Object t, @Nullable MediaType contentType, HttpOutputMessage outputMessage)
			throws IOException, HttpMessageNotWritableException {
		
	}

}
