# 🏦 Bank Management System

A Java-based console application to manage customer bank accounts — including account creation, secure PIN-based authentication, deposits, withdrawals, balance inquiries, and transaction history. Built using core Object-Oriented Programming (OOP) principles.

## ✨ Features

- **Account Management** – Create new customer accounts with a unique auto-generated account number
- **Secure Authentication** – PIN-based login required before any transaction can be performed
- **Deposits & Withdrawals** – Perform transactions with real-time balance updates
- **Balance Inquiry** – Instantly check current account balance
- **Mini Statement** – View recent transaction history with timestamps
- **Change PIN** – Update account PIN securely (requires current PIN)
- **Data Persistence** – Account data is saved to disk (`bank_data.ser`) so it's retained between program runs
- **Input Validation & Custom Exceptions** – Handles invalid input, insufficient funds, and invalid credentials gracefully

## 🛠️ Tech Stack

- **Language:** Java (JDK 8+)
- **Concepts Used:** Object-Oriented Programming (Encapsulation, Abstraction), Custom Exceptions, Collections (HashMap, ArrayList), File I/O & Object Serialization, Exception Handling

## 📁 Project Structure

```
BankManagementSystem/
├── src/
│   ├── BankManagementSystem.java      # Main class - console menu & program entry point
│   ├── Bank.java                      # Core banking engine - manages accounts & persistence
│   ├── Account.java                   # Represents a customer's bank account
│   ├── Transaction.java               # Represents a single transaction record
│   ├── InsufficientFundsException.java
│   ├── InvalidCredentialsException.java
│   └── AccountNotFoundException.java
├── README.md
└── .gitignore
```

## 🚀 How to Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/BankManagementSystem.git
   cd BankManagementSystem/src
   ```

2. **Compile the source code**
   ```bash
   javac *.java
   ```

3. **Run the application**
   ```bash
   java BankManagementSystem
   ```

## 📋 Sample Usage

```
=================================================
      WELCOME TO JAVA BANK MANAGEMENT SYSTEM
=================================================

----------------- MAIN MENU -----------------
1. Create New Account
2. Login to Existing Account
3. Exit
----------------------------------------------
Enter your choice: 1

--- Create New Account ---
Enter your full name: John Doe
Set a 4-digit PIN: 1234
Enter initial deposit amount (min Rs. 500): 5000

Account created successfully!
Your Account Number is: ACC10001
```

## 🔮 Future Enhancements

- Add GUI using JavaFX or Swing
- Migrate persistence layer to a relational database (MySQL/PostgreSQL) using JDBC
- Add fund transfer between accounts
- Add admin dashboard to view all accounts and system statistics
- Add password hashing (e.g., BCrypt) instead of plain-text PIN storage
- Export mini statement as a PDF

## 📝 Notes

This project was built as a learning exercise to apply core Java and OOP concepts in a practical, real-world-style application. Feedback and suggestions are welcome!

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
