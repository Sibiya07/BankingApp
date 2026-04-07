package com.virtusa.main;

import java.util.Scanner;

import com.virtusa.model.Account;
import com.virtusa.model.Customer;
import com.virtusa.model.User;
import com.virtusa.model.SavingsAccount;
import com.virtusa.model.CurrentAccount;

import com.virtusa.service.BankService;
import com.virtusa.util.AccountGenerator;
import com.virtusa.util.FileUtil;

public class BankingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();

        FileUtil.writeHeader("accounts.txt","AccNo      Name            Type       Balance");
        FileUtil.writeHeader("accounts.txt","------------------------------------------");

        FileUtil.writeHeader("transactions.txt","AccNo      Name            Type        Amount       Balance       DateTime");
        FileUtil.writeHeader("transactions.txt","----------------------------------------------------");

        FileUtil.writeHeader("customer.txt","AccNo      Name            Email              Phone        Address");
        FileUtil.writeHeader("customer.txt","--------------------------------------------------------------------------");

    
        User user = new User("admin", "1234");

        System.out.println("------ LOGIN ------");

        while (true) {
            System.out.print("Enter Username: ");
            String uname = sc.next();

            System.out.print("Enter Password: ");
            String pass = sc.next();

            if (user.login(uname, pass)) {
                System.out.println("Login Successful ");
                break;
            } else {
                System.out.println("Invalid Credentials.Try again");
            }
        }

        System.out.println("=====================================");
        System.out.println("        WELCOME TO VIRTUSA BANK      ");
        System.out.println("=====================================");

        while (true) {

            System.out.println("\n------------- MENU -------------");
            System.out.println("1  Create Account");
            System.out.println("2  View Accounts");
            System.out.println("3  Deposit Money");
            System.out.println("4  Withdraw Money");
            System.out.println("5  View Transactions");
            System.out.println("6  View Customers");
            System.out.println("7  Exit");
            System.out.println("---------------------------------");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.println("\n------ CREATE ACCOUNT ------");

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    System.out.println("Select Account Type:");
                    System.out.println("1. Savings");
                    System.out.println("2. Current");
                    int type = sc.nextInt();

                    int accNo = AccountGenerator.generateAccountNumber();
                    Customer customer = new Customer(name, email, phone, address);

                    Account acc;

                    if (type == 1) {
                        acc = new SavingsAccount(accNo, customer, bal);
                    } else {
                        acc = new CurrentAccount(accNo, customer, bal);
                    }

                    bank.addAccount(acc);

                    String customerData = String.format("%-10d %-15s %-20s %-12s %-20s",
                            accNo,
                            name,
                            email,
                            phone,
                            address);

                    FileUtil.save(customerData, "customer.txt");

                    System.out.println("\nAccount Created Successfully!");
                    System.out.println("Account Number: " + accNo);
                    System.out.println("------------------------------");

                    break;

                case 2:

                    System.out.println("\n------ ACCOUNT LIST ------");

                    if (bank.getAccounts().isEmpty()) {

                        System.out.println("No accounts found.");

                    } else {

                        System.out.println("------------------------------------------------");
                       System.out.printf("%-10s %-15s %-10s %-10s\n", "AccNo", "Name", "Type", "Balance");
                        System.out.println("------------------------------------------------");

                        for (Account a : bank.getAccounts()) {

                            System.out.printf("%-10d %-15s %-10.2f\n",
                                    a.getAccountNumber(),
                                    a.getCustomer().getName(),
                                    a.getBalance());
                        }

                        System.out.println("------------------------------------------------");
                    }

                    break;

                case 3:

                    System.out.print("Enter Account Number: ");
                    int accNoDep = sc.nextInt();

                    System.out.print("Enter Amount to Deposit: ");
                    double dep = sc.nextDouble();

                    bank.deposit(accNoDep, dep);

                    break;

                case 4:

                    System.out.print("Enter Account Number: ");
                    int accNoWit = sc.nextInt();

                    System.out.print("Enter Amount to Withdraw: ");
                    double wit = sc.nextDouble();

                    bank.withdraw(accNoWit, wit);

                    break;

                case 5:

                    bank.showTransactions();
                    break;

                case 6:

                    bank.viewCustomers();
                    break;

                case 7:

                    System.out.println("\nThank you for using Virtusa Bank ");
                    sc.close();
                    System.exit(0);
                    break;

                default:

                    System.out.println("Invalid Choice! Please try again.");
            }
        }
    }
}