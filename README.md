#  Banking System Simulation

##  Description
This project is a console-based Banking System developed using Core Java. It simulates real-world banking operations such as account creation, deposits, withdrawals, and fund transfers. The system uses file handling to store customer, account, and transaction data in text files.

---

##  Features
- Create Savings & Current Accounts  
- Deposit Money  
- Withdraw Money  
- Transfer Funds  
- Balance Inquiry  
- Transaction History  
- File-based data storage  

---

##  Project Structure
```
BankingSystem/
│
├── data/
│   ├── customers.txt
│   ├── accounts.txt
│   └── transactions.txt
│
└── com/virtusa/
    ├── main/
    │   └── BankingApp.java
    ├── model/
    │   ├── Account.java
    │   ├── SavingsAccount.java
    │   ├── CurrentAccount.java
    │   ├── Customer.java
    │   └── Transaction.java
    ├── service/
    │   └── BankingService.java
    └── exception/
        └── InsufficientBalanceException.java
```

---

##  Data Files
All data is stored in the `data/` folder:

- `customers.txt` → Stores customer details  
- `accounts.txt` → Stores account details  
- `transactions.txt` → Stores transaction history  

---
##  Technologies Used
- Java  
- Object-Oriented Programming (OOP)  
- File Handling  

---


##  Author
Sibiya Jasemine M
