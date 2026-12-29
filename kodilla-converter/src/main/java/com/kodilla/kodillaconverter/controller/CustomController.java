package com.kodilla.kodillaconverter.controller;

import com.kodilla.kodillaconverter.domain.MyCustomAtClass;
import com.kodilla.kodillaconverter.domain.MyCustomClass;
import com.kodilla.kodillaconverter.domain.MyCustomDataPersonClass;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/custom/")
public class CustomController {

	@PostMapping(path = "add")
	public void acceptCustomTextType(@RequestBody MyCustomClass customObject) {
		System.out.println(customObject.getFieldOne());
		System.out.println(customObject.getFieldTwo());
		System.out.println(customObject.getFieldThree());
	}
	
	@PostMapping(path = "at")
	public void acceptCustomAtTextType(@RequestBody MyCustomAtClass customAtObject) {
		System.out.println(customAtObject.getUser());
		System.out.println(customAtObject.getDomena());
		
	}
	
	@PostMapping(path = "semicolon")
	public void acceptCustomSemicolonType(
	        @RequestBody MyCustomDataPersonClass customJsonObject) {

	    System.out.println(customJsonObject.getId());
	    System.out.println(customJsonObject.getName());
	    System.out.println(customJsonObject.getContact().getMail());
	    System.out.println(customJsonObject.getContact().getPhone());
	}

}