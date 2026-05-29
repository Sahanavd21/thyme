package com.jsp.Boot_p2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class TestController {
	@GetMapping("/hi")
	public String msg() {
		return "welcome to spring boot class";
	}
	@PostMapping("/hello")
	public String info() {
		return "good morning";
	}
	
}
