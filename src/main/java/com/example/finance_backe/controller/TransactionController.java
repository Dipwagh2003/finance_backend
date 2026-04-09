package com.example.finance_backe.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.finance_backe.dto.TransactionDTO;
import com.example.finance_backe.model.Transaction;
import com.example.finance_backe.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

 // ✅ FIX 1: Add ResponseEntity (better API response)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Transaction> create(@Valid @RequestBody TransactionDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }
    
    // ✅ FIX 2: Wrap response
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @GetMapping
    public ResponseEntity<List<Transaction>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
    
    // ✅ FIX 3: ADD @Valid (MOST IMPORTANT 🔥)
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Transaction> update(
            @PathVariable String id,
            @Valid @RequestBody TransactionDTO dto   // ⭐ validation added
    ) {
        return ResponseEntity.ok(service.update(id, dto));
    }
    
    // ✅ FIX 4: Return response instead of void
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.ok("Transaction deleted successfully");
    }
    
    
    public ResponseEntity<List<Transaction>> filterTransactions(
    		@RequestParam(required = false)
    		@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    		LocalDate startDate,
    		
    		@RequestParam(required = false)
    		@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    		LocalDate endDate,
    		
    		
    		
    		@RequestParam(required = false) String category,
    		@RequestParam(required = false) String type
    		)  {
    	return ResponseEntity.ok(
    			service.filter(startDate, endDate, category, type));
    }
    
    
    
}