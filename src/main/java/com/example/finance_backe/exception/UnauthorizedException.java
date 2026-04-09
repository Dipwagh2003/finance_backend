package com.example.finance_backe.exception;

public class UnauthorizedException extends RuntimeException{

	public UnauthorizedException(String msg) {
		super(msg);
	}
}
