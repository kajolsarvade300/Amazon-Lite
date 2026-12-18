package com.demoECommerce.Amazon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.demoECommerce.Amazon.entity.Product;
import com.demoECommerce.Amazon.service.CatagoryService;
import com.demoECommerce.Amazon.service.ProductService;

@Controller
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	private CatagoryService catagoryService;
	
	@Autowired
	private ProductService productService;
	
	@GetMapping("/addProduct")
	public String saveProductForm(Model model) {
		model.addAttribute("product", new Product());
		model.addAttribute("catagories",catagoryService.getAllCatagories());
		return "product-form";
	}
	
	@PostMapping("/save")
	public String saveProduct(@ModelAttribute Product product) {
		productService.saveProduct(product);
		return "redirect:/product/addProduct";
	}
	
//	@GetMapping("/catagory/{id}")
//	public List<Product> showProductByCatagory(@PathVariable long id,Model model) {
//		List<Product> products=productService.getProductByCatagory(id);
//		model.addAttribute("products",products);
//		return products;
//		
//	}
	
	 @GetMapping("/catagory/{id}")
	    public String getProductsByCatagory(@PathVariable long id, Model model) {

	        model.addAttribute("products",
	                productService.getProductsByCatagory(id));

	        return "products";
	    }
	

}
