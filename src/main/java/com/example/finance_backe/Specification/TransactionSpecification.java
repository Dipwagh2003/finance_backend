package com.example.finance_backe.Specification;

import java.time.LocalDate;

import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import com.example.finance_backe.model.Transaction;

public class TransactionSpecification {


	public static Query hasCategory(String category){
		Query query = new Query();
		if(category != null) {
			query.addCriteria(Criteria.where("category").is(category));
		}
		return query;
	}

	public static Query hasType(String type) {
		Query query = new Query();
	    if (type != null) {
	    	query.addCriteria(Criteria.where("type").is(type));
	    }
	    return query;
	}

	public static Query dateBetween(LocalDate start, LocalDate end) {
		Query query = new Query();
	    if (start != null && end != null) {
	    	query.addCriteria(Criteria.where("date").gte(start).lte(end));
	    }
	    return query;
	}

	public static Query buildQuery(String category, String type, LocalDate startDate, LocalDate endDate) {
		Query query = new Query();

		if (category != null) {
			query.addCriteria(Criteria.where("category").is(category));
		}

		if (type != null) {
			query.addCriteria(Criteria.where("type").is(type));
		}

		if (startDate != null && endDate != null) {
			query.addCriteria(Criteria.where("date").gte(startDate).lte(endDate));
		}

		return query;
	}
}

