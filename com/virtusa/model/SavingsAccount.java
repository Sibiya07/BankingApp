package com.virtusa.model;

import com.virtusa.exception.InsufficientBalanceException;

public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 500;

    public SavingsAccount(int accNo, Customer customer, double balance) {
        super(accNo, customer, balance,"Savings");
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (balance - amount < MIN_BALANCE) {
            throw new InsufficientBalanceException("Minimum balance of 500 required!");
        }
        balance -= amount;
    }
}