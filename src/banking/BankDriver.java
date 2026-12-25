package banking;

import java.io.*;

public class BankDriver {

    public static void main(String[] args) {

        BankSystem bank = new BankSystem();

        // Create two accounts
        BankAccount a1 = bank.createAccount(
                "Alex", "Abbotsford",
                "1234567890", "alex@example.com", 500);

        BankAccount a2 = bank.createAccount(
                "John", "Surrey",
                "9876543210", "john@example.com", 1000);

        // Print both account numbers
        System.out.println(a1.getAccountNumber());
        System.out.println(a2.getAccountNumber());

        // Deposit money
        a1.deposit(200);
        System.out.println("After deposit: " + a1.getBalance());

        // Withdraw money
        a1.withdraw(100);
        System.out.println("After withdrawal: " + a1.getBalance());

        // Find account
        System.out.println(bank.findAccount(10001));

        // Close second account
        bank.closeAccount(10002);
        System.out.println("Accounts remaining: "
                + bank.getAccounts().size());

        // Save and load accounts
        try {
            BankStorage.save(bank);
            System.out.println("Accounts saved successfully.");

            BankSystem loadedBank = BankStorage.load();
            System.out.println("Loaded account:");
            System.out.println(loadedBank.findAccount(10001));

        } catch (IOException e) {
            System.out.println(e.getMessage());

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
