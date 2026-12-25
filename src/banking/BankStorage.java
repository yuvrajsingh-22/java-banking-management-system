package banking;

import java.io.*;

public class BankStorage {

    // Save banking information
    public static void save(BankSystem bank) throws IOException {

        FileOutputStream fos = new FileOutputStream("accounts.txt");

        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(bank);

        oos.close();
    }

    // Load banking information
    public static BankSystem load()
            throws IOException, ClassNotFoundException {

        FileInputStream fis = new FileInputStream("accounts.txt");

        ObjectInputStream ois = new ObjectInputStream(fis);

        BankSystem bank = (BankSystem) ois.readObject();

        ois.close();

        return bank;
    }
}