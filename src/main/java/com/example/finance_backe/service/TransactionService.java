package com.example.finance_backe.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import com.example.finance_backe.Specification.TransactionSpecification;
import com.example.finance_backe.dto.TransactionDTO;
import com.example.finance_backe.model.Transaction;
import com.example.finance_backe.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionService {

	@Autowired
	private TransactionRepository repo;

	@Autowired
	private MongoTemplate mongoTemplate;


	public Transaction create(TransactionDTO dto) {
		Transaction transaction = new Transaction();

		transaction.setAmount(dto.getAmount());
		transaction.setCategory(dto.getCategory());
		transaction.setType(dto.getType());
		transaction.setDate(dto.getDate());
		transaction.setDescription(dto.getDescription());

		return repo.save(transaction);


	}


	public List<Transaction> getAll(){
		return repo.findAll();
	}


	public Transaction update(String id, TransactionDTO dto) {
		Transaction transaction = repo.findById(id).orElseThrow(() ->
		new RuntimeException("Transaction not found with id: " + id));

		transaction.setAmount(dto.getAmount());
		transaction.setCategory(dto.getCategory());
		transaction.setType(dto.getType());
		transaction.setDate(dto.getDate());
		transaction.setDescription(dto.getDescription());
		
		return repo.save(transaction);
		
	}
	
	
	
	public void delete(String id) {
		Transaction transaction = repo.findById(id)
				.orElseThrow(() ->
				new RuntimeException("Transaction not found with id: "+id));

		repo.delete(transaction);
	}


	public List<Transaction> filter(LocalDate startDate, LocalDate endDate, String category, String type){

		// Build MongoDB query using TransactionSpecification
		Query query = TransactionSpecification.buildQuery(category, type, startDate, endDate);

		return mongoTemplate.find(query, Transaction.class);
	}
}