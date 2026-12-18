package com.demoECommerce.Amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demoECommerce.Amazon.entity.User;
import com.demoECommerce.Amazon.service.RoleService;
import com.demoECommerce.Amazon.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	RoleService roleService;
	
	@Autowired
	UserService userService;
	
	@GetMapping("/signup")
	public String signupPage(Model model) {
		
		model.addAttribute("user",new User());
		model.addAttribute("roles",roleService.getAllRoles());
		
		return "signup";
		
	}
	 
	@PostMapping("/save")
	public String saveUser(@ModelAttribute User user) {
		userService.saveUser(user);
		
		return "redirect:/users/login";
	}
	
	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}
	
	@PostMapping("/login")
	public String login(@RequestParam String email,
	                    @RequestParam String password,
	                    Model model) {

	    User user = userService.login(email, password);

	    if (user != null) {
	        return "redirect:/catagoryHome/home";
	    }

	    model.addAttribute("error", "Invalid Email or Password");
	    return "login";
	}

}
