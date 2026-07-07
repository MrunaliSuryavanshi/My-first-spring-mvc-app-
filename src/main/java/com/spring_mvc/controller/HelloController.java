package com.spring_mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class HelloController {
	
//	@RequestMapping(method = RequestMethod.GET, value = "/hello")
	@GetMapping("/hello")
	public String greet(Model model)
	{
		model.addAttribute("message", "Welcome To My First Spring MVC app!!");
		return "home";
	}
	
	@RequestMapping(method = RequestMethod.GET, value = "/welcome")
	public String greetWelcome(Model model)
	{
		model.addAttribute("message", "Welcome Java Developers!!!");
		return "home";
	}
	

}
