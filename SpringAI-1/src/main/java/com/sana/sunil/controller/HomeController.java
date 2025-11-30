package com.sana.sunil.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sana.sunil.ServiceLayer.AIService;

@RestController
public class HomeController {

	@Autowired
	private AIService a;

	public AIService getA() {
		return a;
	}

	public void setA(AIService a) {
		this.a = a;
	}
	
	
	@PostMapping("/home")
	public String getDetails(@RequestBody String joke)
	{
		return a.getJoke(joke);
	}
	
}
