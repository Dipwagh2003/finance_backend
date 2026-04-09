package com.example.finance_backe.service;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.aggregation.ProjectionOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;

import com.example.finance_backe.model.Transaction;
import com.example.finance_backe.repository.TransactionRepository;

@Service
public class DashboardService {

	@Autowired
	private TransactionRepository repo;

	@Autowired
	private MongoTemplate mongoTemplate;

	public Map<String, Double> summary(String userId){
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
		MatchOperation matchOperation = Aggregation.match(Criteria.where("type").is(type));
		GroupOperation groupOperation = Aggregation.group("$date")
			.first("$date").as("date")
			.sum("$amount").as("total");
		ProjectionOperation projectionOperation = Aggregation.project("total")
			.and("date").extractMonth().as("month");

		Aggregation aggregation = Aggregation.newAggregation(matchOperation, groupOperation, projectionOperation);
		AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, "transactions", Map.class);

		Map<Integer, Double> data = new LinkedHashMap<>();
		for (Map result : results) {
			Integer month = (Integer) result.get("month");
			Double total = (Double) result.get("total");
			data.put(month, total);
		}
		return data;
	}


	public Map<Integer, Double> getYearlySummary(String type) {
		MatchOperation matchOperation = Aggregation.match(Criteria.where("type").is(type));
		GroupOperation groupOperation = Aggregation.group("$date")
			.first("$date").as("date")
			.sum("$amount").as("total");
		ProjectionOperation projectionOperation = Aggregation.project("total")
			.and("date").extractYear().as("year");

		Aggregation aggregation = Aggregation.newAggregation(matchOperation, groupOperation, projectionOperation);
		AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, "transactions", Map.class);

		Map<Integer, Double> data = new LinkedHashMap<>();
		for (Map result : results) {
			Integer year = (Integer) result.get("year");
			Double total = (Double) result.get("total");
			data.put(year, total);
		}
		return data;
	}
}

