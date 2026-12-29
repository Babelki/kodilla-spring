package com.kodilla.kodillaconverter.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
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

public class MyCustomAtConverter implements HttpMessageConverter<Object> {

	@Override
	public boolean canRead(Class<?> clazz, @Nullable MediaType mediaType) {
		return clazz.getName().equals("com.kodilla.kodillaconverter.domain.MyCustomAtClass") &&  
				mediaType.getSubtype().equals("plain") && mediaType.getType().equals("text");
	}

	@Override
	public boolean canWrite(Class<?> clazz, @Nullable MediaType mediaType) {
		return clazz.getName().equals("com.kodilla.kodillaconverter.domain.MyCustomAtClass") &&  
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
				   
				String[] nodes = builder.toString().split("@");
				return new MyCustomAtClass(nodes[0], nodes[1]);
	}

	@Override
	public void write(Object t, @Nullable MediaType contentType, HttpOutputMessage outputMessage)
			throws IOException, HttpMessageNotWritableException {
		
	}

}
