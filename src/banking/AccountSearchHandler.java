package banking;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;

public class AccountSearchHandler implements ActionListener {

    private BankSystem bank;
    private JTextField txtAccountNumber;
    private JLabel lblNameValue;
    private JLabel lblBalanceValue;
    private JLabel lblStatus;
    private JButton btnConfirm;

    public AccountSearchHandler(BankSystem bank,
            JTextField txtAccountNumber,
            JLabel lblNameValue,
            JLabel lblBalanceValue,
            JLabel lblStatus,
            JButton btnConfirm) {

        this.bank = bank;
        this.txtAccountNumber = txtAccountNumber;
        this.lblNameValue = lblNameValue;
        this.lblBalanceValue = lblBalanceValue;
        this.lblStatus = lblStatus;
        this.btnConfirm = btnConfirm;
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int accountNumber =
                    Integer.valueOf(txtAccountNumber.getText());

            BankAccount account = bank.findAccount(accountNumber);

            if (account != null) {

                lblNameValue.setText(account.getName());

                lblBalanceValue.setText("" + account.getBalance());

                lblStatus.setText("Account found.");

                txtAccountNumber.setEditable(false);

                btnConfirm.setEnabled(true);

            } else {

                lblStatus.setText("Account not found.");
                btnConfirm.setEnabled(false);
            }

        } catch (NumberFormatException ex) {

            lblStatus.setText("Please enter a valid account number.");
            btnConfirm.setEnabled(false);
        }
    }
}