package com.example.finance_backe.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.finance_backe.model.User;
import com.example.finance_backe.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

	@Autowired
	private DashboardService service;

	@GetMapping("/summary")
	public Map<String, Double> summary(){
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		User user = (User) authentication.getPrincipal();
		return service.summary(user.getId());
	}

	@GetMapping("/monthly")
	public ResponseEntity<Map<Integer, Double>> getMonthlySummary(@RequestParam String type){
		return ResponseEntity.ok(service.getMonthlySummary(type));
	}
}
