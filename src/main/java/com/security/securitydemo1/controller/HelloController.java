package com.security.securitydemo1.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/greet")
	public String hello(HttpServletRequest request){

		CsrfToken csrfToken = (CsrfToken) request.getAttribute("_csrf");

		return "Welcome to spring security -> " + request.getSession().getId() + " " + csrfToken;

	}

	@GetMapping("/home")
	public String homePage(HttpServletRequest request){
		return "Home page -> " + request.getSession().getId();
	}

	@GetMapping("/about")
	public String aboutUs(HttpServletRequest request){
		return "About Page -> " + request.getSession().getId();
	}

}