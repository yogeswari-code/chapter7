package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;


@Controller
public class HomeController {
  
	@RequestMapping("/index")
	
	public String home() {
		
		return "index";
	}
	
}
