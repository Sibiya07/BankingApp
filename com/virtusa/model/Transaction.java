package com.virtusa.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private int accountNumber;
    private String customerName;
    private double amount;
    private double balance;
    private TransactionType type;
    private LocalDateTime dateTime;

    public Transaction(int accountNumber, String customerName, double amount,
                       double balance, TransactionType type){

        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.amount = amount;
        this.balance = balance;
        this.type = type;
        this.dateTime = LocalDateTime.now();
    }

    public int getAccountNumber(){
        return accountNumber;
    }

    public String getCustomerName(){
        return customerName;
    }

    public double getAmount(){
        return amount;
    }

    public double getBalance(){
        return balance;
    }

    public TransactionType getType(){
        return type;
    }

    public LocalDateTime getDateTime(){
        return dateTime;
    }

    @Override
    public String toString(){

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a");

        String formattedDate = dateTime.format(formatter);

        return String.format("%-10d %-15s %-10s %-10.2f %-10.2f %-20s",
                accountNumber,
                customerName,
                type,
                amount,
                balance,
                formattedDate);
    }
}