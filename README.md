# 💰 Bank Account Management System
A simple command-line bank account system built in Java using Object-Oriented Programming (OOP).
Supports creating an account, depositing, withdrawing, checking balance, and viewing account details.

## ✨ Features
- 🏦 Create Account — Set up your account with holder name, account number, and initial balance.

- 💵 Deposit Money — Add money to your account safely.

- 💳 Withdraw Money — Withdraw funds with balance validation.

- 📊 Check Balance — View your current account balance instantly.

- 📄 Account Details — View full account holder information.

- ⚡ Menu-Driven Interface — Simple navigation with numbered options.

## 🛠 How It Works
- BankAccount — Stores account details and handles deposit/withdraw logic.

- BankService — Handles menu options and user interaction.

- BankApp — Entry point that creates an account and starts the service.

- Encapsulation ensures account details are private and accessed via public methods.

## 📌 Requirements
. Java 8 or higher

. A terminal/command prompt

## 🚀 How to Run
1. Compile the program:
```
javac BankAccount.java BankService.java BankApp.java
```
2. Run the program:
```
java BankApp
```
3. Follow the menu prompts to perform banking operations.

## 💻 Example
```
Enter Account Holder Name: John Doe
Enter Account Number: 12345
Enter Initial Balance: ₹5000

--- Bank Menu ---
1. Deposit
2. Withdraw
3. Check Balance
4. Account Details
5. Exit
Choose an option: 1
Enter deposit amount: ₹2000
₹2000 deposited successfully.

--- Bank Menu ---
Choose an option: 3
Current Balance: ₹7000
```
## 👨‍💻 Author
KRISH VERMA