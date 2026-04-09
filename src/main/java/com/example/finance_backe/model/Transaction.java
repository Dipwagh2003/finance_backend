package com.example.finance_backe.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "transactions")
public class Transaction {

	@Id
	private String id;

	private Double amount;
	private String type;
	private String category;
	private LocalDate date;
	private String note;
	private String description;

	private String userId;

	public Transaction() {

	}


	public Transaction(String id, Double amount, String type, String category, LocalDate date, String note, String userId, String description) {
		this.id=id;
		this.amount=amount;
		this.type=type;
		this.category=category;
		this.date=date;
		this.note=note;
		this.description=description;

		this.userId=userId;

	}

	public String getId() {
		return id;
	}


	public Double getAmount() {
		return amount;

	}
	
	public void setAmount(Double amount) {
		this.amount=amount;
		
	}
	
	public String getType() {
		return type;
	}
	
	
	public void setType(String type) {
		this.type=type;
	}
	
	
	public String getCategory() {
		return category;
	}
	
	public void setCategory(String category) {
		this.category=category;
	}
	
	public LocalDate getDate() {
		return date;
	}
	
	public void setDate(LocalDate date) {
		this.date=date;
	}
	
	
	public String getNote() {
		return note;
	}
	
	
	public void setNote(String note) {
		this.note=note;
	}
	
	public String getUserId() {
		return userId;
	}


	public void setUserId(String userId) {
		this.userId=userId;
	}

public String getDescription() {
	return description;
	
}
	
	public void setDescription(String description) {
		this.description=description;
		
	}


	


	
}
