package com.virtusa.service;

import java.util.ArrayList;

import com.virtusa.util.FileUtil;
import com.virtusa.model.Account;
import com.virtusa.model.Transaction;
import com.virtusa.model.TransactionType;

public class BankService {

    private ArrayList<Account> accounts = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();

    public void addAccount(Account acc){

        accounts.add(acc);

        String data = String.format("%-10d %-15s %-10s %-10.2f",
                acc.getAccountNumber(),
                acc.getCustomer().getName(),
                acc.getAccountType(),  
                acc.getBalance());

        FileUtil.save(data, "accounts.txt");
    }

    public Account findAccount(int accNo){

        for(Account a : accounts){
            if(a.getAccountNumber() == accNo){
                return a;
            }
        }

        return null;
    }

    public ArrayList<Account> getAccounts(){
        return accounts;
    }

    public void deposit(int accNo, double amount){

        Account acc = findAccount(accNo);

        if(acc != null){

            acc.deposit(amount);

            Transaction t = new Transaction(
                accNo,
                acc.getCustomer().getName(),
                amount,
                acc.getBalance(),
                TransactionType.DEPOSIT
            );

            transactions.add(t);
            FileUtil.save(t.toString(), "transactions.txt");

            System.out.println("Money Deposited Successfully");
        }
        else{
            System.out.println("Account not found");
        }
    }

    public void withdraw(int accNo, double amount){

        Account acc = findAccount(accNo);

        if(acc != null){

            try{

                acc.withdraw(amount);

                Transaction t = new Transaction(
                    accNo,
                    acc.getCustomer().getName(),
                    amount,
                    acc.getBalance(),
                    TransactionType.WITHDRAW
                );

                transactions.add(t);
                FileUtil.save(t.toString(), "transactions.txt");

                System.out.println("Money Withdrawn Successfully");
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
        else{
            System.out.println("Account not found");
        }
    }

    public void showTransactions(){

        if(transactions.isEmpty()){
            System.out.println("No transactions available");
        }
        else{

            System.out.println("\n----------- TRANSACTION HISTORY -----------");

            System.out.printf("%-10s %-15s %-10s %-10s %-10s %-20s\n",
                    "AccNo","Name","Type","Amount","Balance","DateTime");

            System.out.println("---------------------------------------------------------------------");

            for(Transaction t : transactions){
                System.out.println(t);
            }

            System.out.println("---------------------------------------------------------------------");
        }
    }

    public void viewCustomers(){

        if(accounts.isEmpty()){

            System.out.println("\nNo customers found.");

        }
        else{

            System.out.println("\n----------- CUSTOMER LIST -----------");

            System.out.printf("%-10s %-15s %-20s %-12s %-20s\n",
                    "AccNo","Name","Email","Phone","Address");

            System.out.println("--------------------------------------------------------------------------");

            for(Account acc : accounts){

                System.out.printf("%-10d %-15s %-20s %-12s %-20s\n",
                        acc.getAccountNumber(),
                        acc.getCustomer().getName(),
                        acc.getCustomer().getEmail(),
                        acc.getCustomer().getPhone(),
                        acc.getCustomer().getAddress());
            }

            System.out.println("--------------------------------------------------------------------------");
        }
    }
}