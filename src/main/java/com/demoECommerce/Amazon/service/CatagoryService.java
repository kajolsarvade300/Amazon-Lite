package com.demoECommerce.Amazon.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demoECommerce.Amazon.entity.Catagory;
import com.demoECommerce.Amazon.repository.CatagoryRepository;

@Service
public class CatagoryService {
	
	@Autowired
	CatagoryRepository catagoryRepository;
	
	public void saveCatagory(Catagory catagory) {
		catagoryRepository.save(catagory);
	}
	
	public List<Catagory> getAllCatagories(){
		return catagoryRepository.findAll();
	}

}
