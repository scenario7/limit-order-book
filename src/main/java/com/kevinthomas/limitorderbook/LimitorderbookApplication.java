package com.kevinthomas.limitorderbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication

@RestController
@RequestMapping("/api/v1")
public class LimitorderbookApplication {

	public static void main(String[] args) {
		SpringApplication.run(LimitorderbookApplication.class, args);
	}

	@GetMapping("/hello")
	public String testMethod(){
		String s = "Hello this is my first Java Spring boot project";
		return s;
	}

}
