package com.demoECommerce.Amazon.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demoECommerce.Amazon.entity.User;
import com.demoECommerce.Amazon.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;
	
	public void saveUser(User user) {
		userRepository.save(user);
	}
	
	public void deleteUser(long id) {
		userRepository.deleteById(id);
	}
	
	public void updateUser(long id, User updatedUser) {
		Optional<User> u=userRepository.findById(id);
		u.get().setFirstName(updatedUser.getFirstName());
		u.get().setLastName(updatedUser.getLastName());
		u.get().setEmail(updatedUser.getEmail());
		u.get().setPassword(updatedUser.getPassword());
		u.get().setRole(updatedUser.getRole());
		
		userRepository.save(u.get());
	}

	public User login(String email, String password) {
		 User user = userRepository.findByEmail(email);

		    if (user != null && user.getPassword().equals(password)) {
		        return user;
		    }

		    return null;
	}

}
