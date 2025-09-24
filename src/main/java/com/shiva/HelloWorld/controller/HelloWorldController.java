package com.shiva.HelloWorld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
	@GetMapping(value ="/s")
	public String index() {
		return "Greetings from Spring Boot!";
	}
}
