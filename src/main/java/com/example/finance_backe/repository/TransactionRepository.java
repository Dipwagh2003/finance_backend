package com.example.finance_backe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.finance_backe.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>, 
JpaSpecificationExecutor<Transaction>{

	List<Transaction> findByUserId(Long userId);
	
	@Query("""
		    SELECT MONTH(t.date), SUM(t.amount)
		    FROM Transaction t
		    WHERE t.type = :type
		    GROUP BY MONTH(t.date)
		    ORDER BY MONTH(t.date)
		""")
		List<Object[]> getMonthlySummary(@Param("type") String type);
		
		
		@Query("""
			    SELECT YEAR(t.date), SUM(t.amount)
			    FROM Transaction t
			    WHERE t.type = :type
			    GROUP BY YEAR(t.date)
			    ORDER BY YEAR(t.date)
			""")
			List<Object[]> getYearlySummary(@Param("type") String type);
			
			
			@Query("""
				    SELECT t.category, SUM(t.amount)
				    FROM Transaction t
				    GROUP BY t.category
				""")
				List<Object[]> getCategorySummary();
		
}
