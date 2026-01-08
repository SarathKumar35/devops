package com.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class DevOpsController {

	@GetMapping(value = "/get")
	public String get() {
		return "Hello World"; 											// http://localhost:8080/get
	}

	@GetMapping(value = "/gets")
	public int gets() {
		return 20; 														// http://localhost:8080/gets
	}
}

