package com.alpha.Banking_app.Exceptions;

public class AccountNotFoundException  extends RuntimeException{

	public AccountNotFoundException(String message) {
		super(message);
	}
}
