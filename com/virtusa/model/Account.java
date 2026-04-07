package com.virtusa.model;

import com.virtusa.exception.InsufficientBalanceException;

public abstract class Account {

    protected int accountNumber;
    protected Customer customer;
    protected double balance;
    protected String accountType;   

    public Account(int accountNumber, Customer customer, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = balance;
        this.accountType = accountType;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {   
        return accountType;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public abstract void withdraw(double amount) throws InsufficientBalanceException;
}