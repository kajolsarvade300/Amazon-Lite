package com.demoECommerce.Amazon.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demoECommerce.Amazon.entity.Role;
import com.demoECommerce.Amazon.repository.RoleRepository;

@Service
public class RoleService {
	
	@Autowired
	RoleRepository roleRepository;
	
	 
	    public Role saveRole(Role role) {
	        return roleRepository.save(role);
	    }

	  
	    public List<Role> getAllRoles() {
	        return roleRepository.findAll();
	    }

}
