package banking;

import java.util.ArrayList;
import java.io.Serializable;

public class BankSystem implements Serializable {

    private ArrayList<BankAccount> accounts;
    private int nextAccountNumber;

    // Constructor
    public BankSystem() {
        accounts = new ArrayList<BankAccount>();
        nextAccountNumber = 10001;
    }

    // Create a new bank account
    public BankAccount createAccount(String name, String address,
            String phone, String email, double openingBalance) {

        BankAccount account = new BankAccount(
                nextAccountNumber, name, address,
                phone, email, openingBalance);

        accounts.add(account);
        nextAccountNumber++;

        return account;
    }

    // Search for an account
    public BankAccount findAccount(int accountNumber) {

        for (int i = 0; i < accounts.size(); i++) {

            BankAccount account = accounts.get(i);

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    // Close an account
    public boolean closeAccount(int accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            accounts.remove(account);
            return true;
        }

        return false;
    }

    // Return all accounts
    public ArrayList<BankAccount> getAccounts() {
        return accounts;
    }
}