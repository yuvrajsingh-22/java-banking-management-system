package banking;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JTextArea;

public class FindAccountHandler implements ActionListener {

    private BankSystem bank;
    private JTextField txtAccountNumber;
    private JTextArea txtResult;

    public FindAccountHandler(BankSystem bank,
            JTextField txtAccountNumber,
            JTextArea txtResult) {

        this.bank = bank;
        this.txtAccountNumber = txtAccountNumber;
        this.txtResult = txtResult;
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int accountNumber =
                    Integer.valueOf(txtAccountNumber.getText());

            BankAccount account = bank.findAccount(accountNumber);

            if (account != null) {
                txtResult.setText(account.toString());
            } else {
                txtResult.setText("Account not found.");
            }

        } catch (NumberFormatException ex) {

            txtResult.setText("Please enter a valid account number.");
        }
    }
}