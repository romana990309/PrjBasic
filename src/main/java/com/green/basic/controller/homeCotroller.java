package com.green.basic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class homeCotroller {

	@RequestMapping ("/")
	public String home() {
		return "home";	// /WEB-INF/views/+home+.jsp
	}
	
	@RequestMapping("/test")
	@ResponseBody
	public String test() {
		return "<h2>Hello</h2>";
	}
}
