package com.alpha.Banking_app.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.Banking_app.DTO.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(AccountNotFoundException.class)
	public ResponseEntity<ResponseEntity<String>>  handleAccountNotFoundException() {
		
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatucode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Account Not found");
		rs.setData("Not Found");
		return new ResponseEntity<ResponseEntity<String>>(HttpStatus.NOT_FOUND);
	}
}
