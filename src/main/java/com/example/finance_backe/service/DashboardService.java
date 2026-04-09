package com.example.finance_backe.service;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.finance_backe.model.Transaction;
import com.example.finance_backe.repository.TransactionRepository;

@Service
public class DashboardService {

	@Autowired
	private TransactionRepository repo;
	
	public Map<String, Double> summary(Long userId){
		List<Transaction> list = repo.findByUserId(userId);
		
		double income = list.stream().filter(t -> t.getType().equals("INCOME")).mapToDouble(Transaction::getAmount).sum();
		
		double expense = list.stream().filter(t -> t.getType().equals("EXPENSE")).mapToDouble(Transaction::getAmount).sum();
		
		Map<String, Double> map = new HashMap<>();
		map.put("income", income);
		map.put("expense", expense);
		map.put("balance", income - expense);
		
		return map;
	}
	
	public Map<Integer, Double> getMonthlySummary(String type) {
	    List<Object[]> results = repo.getMonthlySummary(type);

	    Map<Integer, Double> data = new LinkedHashMap<>();
	    for (Object[] row : results) {
	        Integer month = (Integer) row[0];
	        Double total = (Double) row[1];
	        data.put(month, total);
	    }
	    return data;
	}
	
	
	public Map<Integer, Double> getYearlySummary(String type) {
	    List<Object[]> results = repo.getYearlySummary(type);

	    Map<Integer, Double> data = new LinkedHashMap<>();
	    for (Object[] row : results) {
	        Integer year = (Integer) row[0];
	        Double total = (Double) row[1];
	        data.put(year, total);
	    }
	    return data;
	}
}

