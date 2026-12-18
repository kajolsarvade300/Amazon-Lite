package com.demoECommerce.Amazon.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demoECommerce.Amazon.entity.Catagory;
import com.demoECommerce.Amazon.entity.Product;
import com.demoECommerce.Amazon.repository.CatagoryRepository;
import com.demoECommerce.Amazon.repository.ProductRepository;

@Service
public class ProductService {
	
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CatagoryRepository catagoryRepository;
	
	public Product saveProduct(Product product) {
		return productRepository.save(product);
		
	}
//	
//public List<Product> getProductByCatagory(long catagoryId){
//		return productRepository.findByCatagory_Catagory_id(catagoryId);
//	}

	public List<Product> getProductsByCatagory(long id) {

	    Catagory catagory = catagoryRepository.findById(id).orElseThrow();

	    return productRepository.findByCatagory(catagory);
	}
}
