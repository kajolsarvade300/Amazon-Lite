package com.demoECommerce.Amazon.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class DemoController {
	
	
	@GetMapping("/first")
	public String firstMethod() {
		return "Hii, this is your first spring boot request";
	}
@GetMapping("/second")
	public String secondMethod() {
		return "Hii, this is your second spring boot request";
	}

}
