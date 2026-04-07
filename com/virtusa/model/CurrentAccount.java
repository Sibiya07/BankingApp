package com.virtusa.model;

import com.virtusa.exception.InsufficientBalanceException;

public class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 1000;

    public CurrentAccount(int accNo, Customer customer, double balance) {
        super(accNo, customer, balance,"Current");
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (balance - amount < -OVERDRAFT_LIMIT) {
            throw new InsufficientBalanceException("Overdraft limit exceeded!");
        }
        balance -= amount;
    }
}