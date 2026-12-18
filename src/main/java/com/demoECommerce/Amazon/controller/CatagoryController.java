package com.demoECommerce.Amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.demoECommerce.Amazon.entity.Catagory;
import com.demoECommerce.Amazon.entity.User;
import com.demoECommerce.Amazon.service.CatagoryService;

@Controller
@RequestMapping("/catagoryHome")
public class CatagoryController {
	
	@Autowired
	CatagoryService catagoryService;
	
	User user;
	
	
	@GetMapping("/add")
	public String showCatagoryForm(Model model) {
		model.addAttribute("catagory",new Catagory());
		return "catagory-form";
	}
	
	
	@PostMapping("/save")
	public String saveCatagory(@ModelAttribute  Catagory catagory) {
		
	catagoryService.saveCatagory(catagory);
	
	return "redirect:/catagoryHome/add";
	}
	
	@GetMapping("/home")
	public String catagoryHme(Model model) {
		
		model.addAttribute("catagories",catagoryService.getAllCatagories());
		
		return "amazonHome";
		
	}

}
