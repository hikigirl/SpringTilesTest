package com.test.tiles.controller;

import java.lang.annotation.Target;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
	@GetMapping("/index.do")
	public String index() {
		return "index";
	}
	
}
