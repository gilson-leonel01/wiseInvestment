package com.unoplus.www.WiseInvestment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
@SpringBootApplication
public class WiseInvestmentApplication {
	public static void main(String[] args) {
		SpringApplication.run(WiseInvestmentApplication.class, args);
	}

	@GetMapping("/")
	public String sayHello() {
		return "Hello World!";
	}
}
