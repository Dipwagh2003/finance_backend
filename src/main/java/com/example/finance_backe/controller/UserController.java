package com.example.finance_backe.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.finance_backe.model.User;
import com.example.finance_backe.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

	@Autowired
	private UserService service;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public User create(@RequestBody User user) {
		return service.create(user);
		
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public List<User> getAll(){
		return service.getAll();
	}
	
	
	
	
	@PreAuthorize("hasRole('ADMIN')")
	@PatchMapping("/{id}/status")
	public User updateStatus(@PathVariable String id) {
		return service.updateStatus(id);
	}
}
