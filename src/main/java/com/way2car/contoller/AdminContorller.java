package com.way2car.contoller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequestMapping("/admin")
public class AdminContorller {

	@RequestMapping("/adminloginpage")
	public String adminLoginPage() {
		return "AdminLoginPage";
	}
}
