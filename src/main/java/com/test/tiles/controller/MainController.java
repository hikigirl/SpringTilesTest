package com.test.tiles.controller;

import java.lang.annotation.Target;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
	@GetMapping("/index.do")
	public String index() {
		//JSP 호출이 아니라 Tiles Definition 호출하는 방식으로 변경
		return "index";
	}
	
	@GetMapping("/test.do")
	public String test() {
		//JSP 호출이 아니라 Tiles Definition 호출하는 방식으로 변경
		return "test";
	}
}
