package banking;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;

public class TransactionHandler implements ActionListener {

    private BankSystem bank;
    private String operation;
    private JTextField txtAccountNumber;
    private JTextField txtAmount;
    private JLabel lblStatus;
    private BackHandler backHandler;

    public TransactionHandler(BankSystem bank,
            String operation,
            JTextField txtAccountNumber,
            JTextField txtAmount,
            JLabel lblStatus,
            BackHandler backHandler) {

        this.bank = bank;
        this.operation = operation;
        this.txtAccountNumber = txtAccountNumber;
        this.txtAmount = txtAmount;
        this.lblStatus = lblStatus;
        this.backHandler = backHandler;
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int accountNumber =
                    Integer.valueOf(txtAccountNumber.getText());

            BankAccount account = bank.findAccount(accountNumber);

            if (account == null) {
                lblStatus.setText("Account not found.");
                return;
            }

            double amount = Double.valueOf(txtAmount.getText());

            if (operation.equals("Deposit Money")) {

                account.deposit(amount);

            } else if (operation.equals("Withdraw Money")) {

                account.withdraw(amount);
            }

            backHandler.goBack();

        } catch (NumberFormatException ex) {

            lblStatus.setText("Please enter a valid amount.");

        } catch (IllegalArgumentException ex) {

            lblStatus.setText(ex.getMessage());
        }
    }
}