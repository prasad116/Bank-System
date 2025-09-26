package com.alpha.Banking_app.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.Banking_app.Entity.Account;

public interface Account_repository extends JpaRepository<Account, Integer> {

}
