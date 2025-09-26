package com.alpha.Banking_app.Service;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.Banking_app.DTO.ResponseStructure;
import com.alpha.Banking_app.Entity.Account;
import com.alpha.Banking_app.Exceptions.AccountNotFoundException;
import com.alpha.Banking_app.Repository.Account_repository;

@Service
public class Account_Service {

	@Autowired
	public Account_repository arepo;
	
	public ResponseEntity<ResponseStructure<Account>> SaveAccount(Account a) {
	  
		ResponseStructure<Account> rs = new ResponseStructure<Account>();
		rs.setStatucode(HttpStatus.OK.value());
		rs.setData(a);
		rs.setMessage("Account Saved");
		arepo.save(a);
		return new ResponseEntity<ResponseStructure<Account>>(rs,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Account>> findById(int id) {
		Account a =  arepo.findById(id).orElseThrow(()-> new AccountNotFoundException("account with id " + id + "not found"));
		ResponseStructure<Account> rs = new ResponseStructure<Account>();
		rs.setStatucode(HttpStatus.OK.value());
		rs.setData(a);
		rs.setMessage("Account found");
		arepo.findById(id);
		return new ResponseEntity<ResponseStructure<Account>>(rs,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Account>> deposite(int id , double balance) {
		
		Account a =  arepo.findById(id).orElseThrow(()-> new AccountNotFoundException("account with id " + id + "not found"));
		
		double newBalance = a.getBalance()+ balance;
		a.setBalance(newBalance);
		ResponseStructure<Account> rs = new ResponseStructure<Account>();
		rs.setStatucode(HttpStatus.OK.value());
		rs.setData(a);
		rs.setMessage("Amount deposited");
		arepo.save(a);
		return new ResponseEntity<ResponseStructure<Account>>(rs,HttpStatus.OK);	
	}
	
	public ResponseEntity<ResponseStructure<Account>> withdraw(int id , double amount) {
		
		Account a =  arepo.findById(id).orElseThrow(()-> new AccountNotFoundException("account with id " + id + "not found"));
		
		if(a.getBalance() < amount) {
			throw new RuntimeException( "inSufficient Balance");	
		}
		
		double newBalance = a.getBalance() - amount;
		a.setBalance(newBalance);
		ResponseStructure<Account> rs = new ResponseStructure<Account>();
		rs.setStatucode(HttpStatus.OK.value());
		rs.setData(a);
		rs.setMessage("Amount deposited");
		arepo.save(a);
		return new ResponseEntity<ResponseStructure<Account>>(rs,HttpStatus.OK);	
		
	}
	
	public List<Account> findallAccount(){
		
		List<Account> accounts = arepo.findAll();
		
		return accounts;
		
	}
	
	public ResponseEntity<ResponseStructure<Account>> deleteById(int id) {
		Account a =  arepo.findById(id).orElseThrow(()-> new AccountNotFoundException("account with id " + id + "not found"));
		ResponseStructure<Account> rs = new ResponseStructure<Account>();
		rs.setStatucode(HttpStatus.OK.value());
		rs.setData(a);
		rs.setMessage("Account is  deleted");
		arepo.deleteById(id);
		return new ResponseEntity<ResponseStructure<Account>>(rs,HttpStatus.OK);	
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
