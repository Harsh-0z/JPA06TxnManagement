package com.main.demo.jpa06txnmanagement.services;


import com.main.demo.jpa06txnmanagement.entities.BankAccount;
import com.main.demo.jpa06txnmanagement.repositories.JPARepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(propagation = Propagation.REQUIRED)

//--->If one transaction exists than it will join it else it will create new transaction
/*
same way we have the REQUIRES_NEW,NESTED,SUPPORTS,NOT_SUPPORTED,MANDATORY,NEVER

* */


@RequiredArgsConstructor
public class AccountService implements IAccountService {
    private final JPARepo jpaRepo;


    @Override
    //@Transactional  -mandatory for the transaction management
    public String transferMoney(long srcAccountNumber, long destAccountNumber, double amount) {
        withdraw(srcAccountNumber,amount);
        deposit(destAccountNumber,amount);

        return "Transfer Success";
    }

    @Override
    public String deposit(long acno, double amount) {
        BankAccount bankAccount = jpaRepo.findById(acno).orElseThrow(()-> new RuntimeException("Bank Account Not Found"));
        bankAccount.setBalance(bankAccount.getBalance()+amount);
        jpaRepo.save(bankAccount);
        return acno+" deposited with "+amount;
    }

    @Override
    public String withdraw(long acno, double amount) {
        BankAccount bankAccount = jpaRepo.findById(acno).orElseThrow(()-> new RuntimeException("Bank Account Not Found"));
        bankAccount.setBalance(bankAccount.getBalance()-amount);
        jpaRepo.save(bankAccount);
        return acno+"money withdrawn";
    }
}
