package com.telusko.web;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
//@RequestMapping("/controller2")
public class TeluskoController2 
{
	@GetMapping("/info/{nam}/{course}")
	public String displayMessage(@PathVariable("nam") String name,@PathVariable("course") String course,Model model) {
		System.out.println(name+ " is in Controller");
		String response="Hello! "+name+ " Welcome to myy cheese balls";
		model.addAttribute("info",response);
		return "index";
		
	}
	
//	@Autowired
//	private IGreetingService service;x`
//	
//	@GetMapping("/greet1")
//	public String generateWish1(Model model)
//	{
//		String res=service.generateGreeting();
//		model.addAttribute("wish", res + " 2nd controller response");
//		
//		return "greet";
//	}
	
	

}
