package banking;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;

public class CloseAccountHandler implements ActionListener {

    private BankSystem bank;
    private JTextField txtAccountNumber;
    private JLabel lblStatus;
    private JLabel lblNameValue;
    private JLabel lblBalanceValue;
    private JButton btnClose;

    public CloseAccountHandler(BankSystem bank,
            JTextField txtAccountNumber,
            JLabel lblStatus,
            JLabel lblNameValue,
            JLabel lblBalanceValue,
            JButton btnClose) {

        this.bank = bank;
        this.txtAccountNumber = txtAccountNumber;
        this.lblStatus = lblStatus;
        this.lblNameValue = lblNameValue;
        this.lblBalanceValue = lblBalanceValue;
        this.btnClose = btnClose;
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int accountNumber =
                    Integer.valueOf(txtAccountNumber.getText());

            if (bank.closeAccount(accountNumber)) {

                lblStatus.setText("Account closed successfully.");
                lblNameValue.setText("Not selected");
                lblBalanceValue.setText("0.00");

                txtAccountNumber.setText("");
                txtAccountNumber.setEditable(true);

                btnClose.setEnabled(false);

            } else {

                lblStatus.setText("Account not found.");
            }

        } catch (NumberFormatException ex) {

            lblStatus.setText("Please enter a valid account number.");
        }
    }
}