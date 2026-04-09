package com.example.finance_backe.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.finance_backe.dto.SignUpDTO;
import com.example.finance_backe.model.Role;
import com.example.finance_backe.model.User;
import com.example.finance_backe.repository.UserRepository;

@Service
public class UserService {

	
	  @Autowired
	    private UserRepository repo;

	@Autowired
	private PasswordEncoder passwordEncoder;

	   public User create(User user) {
		   user.setEmail(normalizeEmail(user.getEmail()));
		   ensureEmailAvailable(user.getEmail());
		   user.setPassword(passwordEncoder.encode(user.getPassword()));
		   return repo.save(user);
	   }

	   public User signUp(SignUpDTO dto) {
		   User user = new User();
		   user.setName(dto.getName());
		   user.setEmail(normalizeEmail(dto.getEmail()));
		   ensureEmailAvailable(user.getEmail());
		   user.setPassword(passwordEncoder.encode(dto.getPassword()));
		   user.setRole(Role.VIEWER);
		   user.setActive(true);
		   return repo.save(user);
	   }
	   
	   public List<User> getAll(){
		   return repo.findAll();
	   }
	   
	   public User updateStatus(String id) {
		   User user = repo.findById(id)
				   .orElseThrow(() -> new RuntimeException("User not found with id: "+id));
		   
		   user.setActive(!user.isActive());
		   return repo.save(user);
	   }
	   
	   public User signIn(String email, String password) {
		   User user = repo.findByEmail(normalizeEmail(email))
				   .orElseThrow(() -> new RuntimeException("User not found"));
		   
		   if(!isPasswordValid(password, user.getPassword())) {
			   throw new RuntimeException("Invalid password");
		   }
		   
		   if(!user.isActive()) {
			   throw new RuntimeException("User is inactive");
		   }
		   return user;
	   }

	   public User login(String email, String password) {
		   return signIn(email, password);
	   }

	   private boolean isPasswordValid(String rawPassword, String storedPassword) {
		   if (storedPassword == null) {
			   return false;
		   }

		   if (storedPassword.startsWith("$2a$") || storedPassword.startsWith("$2b$") || storedPassword.startsWith("$2y$")) {
			   return passwordEncoder.matches(rawPassword, storedPassword);
		   }

		   return storedPassword.equals(rawPassword);
	   }

	   private String normalizeEmail(String email) {
		   return email == null ? null : email.trim().toLowerCase();
	   }

	   private void ensureEmailAvailable(String email) {
		   if (email != null && repo.existsByEmail(email)) {
			   throw new RuntimeException("Email already exists");
		   }
	   }
}
