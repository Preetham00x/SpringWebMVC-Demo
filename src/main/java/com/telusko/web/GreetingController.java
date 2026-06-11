//package com.telusko.web;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//
//import com.telusko.service.IGreetingService;
//
//import jakarta.servlet.http.HttpServletResponse;
//
//@Controller
////@RequestMapping("/controller1")
//public class GreetingController 
//{
//	@Autowired
//	private IGreetingService service;
//
////	@RequestMapping(value="/greet", method=RequestMethod.GET)
//	@GetMapping("/greeting")
//	public String generateWish1(Model model)
//	{
//		String res=service.generateGreeting();
//		model.addAttribute("wish", res);
//		
//		return "greet";
//	}
//	
//	@GetMapping("/greet2")
//	public String generateWish(Map<String, Object> map)
//	{
//		String res=service.generateGreeting();
//		map.put("wish", res+" map");
//		
//		return "greet";
//	}
//	
//	@GetMapping("/greet")
//	public void generateWish2(Map<String, Object> map)
//	{
//		String res=service.generateGreeting();
//		map.put("wish", res+" void return type");
//		
//		return;
//	}
//	
//	@GetMapping("/servlet1")
//	public void showResponse(HttpServletResponse response) throws IOException
//	{
//		String res=service.generateGreeting();
//		response.setContentType("text/html");
//		PrintWriter pw = response.getWriter();
//		pw.println("<h1> Response coming from servlet method of controller</h1>");
//	}
//}
