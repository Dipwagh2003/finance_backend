package com.example.finance_backe.Specification;

import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

import com.example.finance_backe.model.Transaction;

public class TransactionSpecification {

	
	public static Specification<Transaction> hasCategory(String category){
		return (root, query, cb) -> {
    if(category == null) {
    	return cb.conjunction();
    }
    
    return cb.equal(root.get("category"), category);
	};
}

public static Specification<Transaction> hasType(String type) {
    return (root, query, cb) -> {
        if (type == null) {
            return cb.conjunction();
        }
        return cb.equal(root.get("type"), type);
    };
}
public static Specification<Transaction> dateBetween(LocalDate start, LocalDate end) {
    return (root, query, cb) -> {
        if (start == null || end == null) {
            return cb.conjunction();
        }
        return cb.between(root.get("date"), start, end);
    };
}
}

