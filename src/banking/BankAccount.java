package banking;

import java.io.Serializable;

public class BankAccount implements Serializable {

    private int accountNumber;
    private String name;
    private String address;
    private String phone;
    private String email;
    private double balance;

    // Constructor
    public BankAccount(int accountNumber, String name,
            String address, String phone,
            String email, double balance) {

        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Opening balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.balance = balance;
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be positive.");
        }

        balance = balance + amount;
    }

    // Withdraw money
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive.");
        }

        if (amount > balance) {
            throw new IllegalArgumentException(
                    "Insufficient balance.");
        }

        balance = balance - amount;
    }

    // Display account information
    @Override
    public String toString() {
        return "Account Number: " + accountNumber
                + "\nName: " + name
                + "\nAddress: " + address
                + "\nPhone: " + phone
                + "\nEmail: " + email
                + "\nBalance: $" + balance;
    }
}