package com.alpha.Banking_app.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.alpha.Banking_app.DTO.ResponseStructure;
import com.alpha.Banking_app.Entity.Account;
import com.alpha.Banking_app.Service.Account_Service;
@RestController
public class Controller {
	@Autowired
	public Account_Service aser;
	@PostMapping("saveAccount")
	public ResponseEntity<ResponseStructure<Account>> saveAccont(@RequestBody Account a) {
		return aser.SaveAccount(a);
	}
	@GetMapping("findById/{id}")
	public ResponseEntity<ResponseStructure<Account>> findById(@PathVariable int id ) {
		return aser.findById(id);
	}
	@PutMapping("deposite/{id}/{balance}")
	public ResponseEntity<ResponseStructure<Account>> deposite(@PathVariable int id , @PathVariable double balance) {
		return aser.deposite(id, balance);
	}
	@PutMapping("withdraw/{id}/{amount}")
	public ResponseEntity<ResponseStructure<Account>> withdraw(@PathVariable int id ,@PathVariable double amount) {
		return aser.withdraw(id, amount);
	}
	@GetMapping("findAllAccounts")
	public List<Account> findAllAccounts() {
		return aser.findallAccount();
	}
	@PutMapping("deleteById/{id}")
	public ResponseEntity<ResponseStructure<Account>> deleteAccountById(@PathVariable int id) {
		return aser.deleteById(id);
	}
}
