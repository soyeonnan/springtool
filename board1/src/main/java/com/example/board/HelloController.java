package com.example.board;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

	@GetMapping("/hello")
	public String hello() {
		System.out.println("hello get요청 받음aa");
		
		return "hello.html";
	}
	
	
	@GetMapping("/data")
	@ResponseBody
	public String data() {
	
		return "data요청에 대한 응답 데이터";
	}
	
	@GetMapping("/")
	@ResponseBody
	public String index() {
		
		return "<h1>인덱스 페이지입니다.</h1>";
	}
	
	
	@GetMapping("/hi")
	public String hi(Model model) {
		model.addAttribute("name", "홍길동");
		
		return "hi";
	}
	
	
}
