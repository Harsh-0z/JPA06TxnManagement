package com.main.demo.jpa06txnmanagement.repositories;

import com.main.demo.jpa06txnmanagement.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface JPARepo extends JpaRepository<BankAccount,Long> {

}
