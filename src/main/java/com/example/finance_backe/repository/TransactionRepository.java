package com.example.finance_backe.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.example.finance_backe.model.Transaction;

public interface TransactionRepository extends MongoRepository<Transaction, String>{

	List<Transaction> findByUserId(String userId);

	@Query("{ 'type' : ?0 }")
	List<Transaction> findByType(String type);

	@Query(value = "{ 'type' : ?0 }", fields = "{ 'date' : 1, 'amount' : 1 }")
	List<Transaction> findMonthlyDataByType(String type);

	@Query(value = "{ 'type' : ?0, 'date' : { $gte: ?1, $lte: ?2 } }",
		   fields = "{ 'date' : 1, 'amount' : 1 }")
	List<Transaction> findByTypeAndDateBetween(String type, LocalDate startDate, LocalDate endDate);

	@Query(value = "{ 'type' : ?0 }", fields = "{ 'category' : 1, 'amount' : 1 }")
	List<Transaction> findCategorySummaryByType(String type);
}
