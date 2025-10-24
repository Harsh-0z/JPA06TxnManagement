package com.main.demo.jpa06txnmanagement.services;

public interface IAccountService {
    public String transferMoney(long srcAccountNumber, long destAccountNumber, double amount);

    public String deposit(long acno,double amount);

    public String withdraw(long acno, double amount);

}
