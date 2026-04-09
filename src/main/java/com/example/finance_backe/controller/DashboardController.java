package com.example.finance_backe.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.finance_backe.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

	@Autowired
	private DashboardService service;
	
	@GetMapping("/summary")
	public Map<String, Double> summary(){
		return service.summary(1L);
	}
	
	@GetMapping("/monthly")
	public ResponseEntity<Map<Integer, Double>> getMonthlySummary(@RequestParam String type){
		return ResponseEntity.ok(service.getMonthlySummary(type));
	}
}
