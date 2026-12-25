package banking;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;

public class CreateAccountHandler implements ActionListener {

    private BankSystem bank;
    private JTextField txtName;
    private JTextField txtAddress;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JTextField txtBalance;
    private JLabel lblAccountValue;
    private JLabel lblStatus;

    public CreateAccountHandler(BankSystem bank,
            JTextField txtName, JTextField txtAddress,
            JTextField txtPhone, JTextField txtEmail,
            JTextField txtBalance, JLabel lblAccountValue,
            JLabel lblStatus) {

        this.bank = bank;
        this.txtName = txtName;
        this.txtAddress = txtAddress;
        this.txtPhone = txtPhone;
        this.txtEmail = txtEmail;
        this.txtBalance = txtBalance;
        this.lblAccountValue = lblAccountValue;
        this.lblStatus = lblStatus;
    }

    public void actionPerformed(ActionEvent e) {

        try {

            String name = txtName.getText();
            String address = txtAddress.getText();
            String phone = txtPhone.getText();
            String email = txtEmail.getText();

            if (name.equals("") || address.equals("")
                    || phone.equals("") || email.equals("")) {

                lblStatus.setText("Please complete all fields.");
                return;
            }

            double balance = Double.valueOf(txtBalance.getText());

            BankAccount account = bank.createAccount(
                    name, address, phone, email, balance);

            lblAccountValue.setText("" + account.getAccountNumber());

            lblStatus.setText("Account created successfully.");

            txtName.setText("");
            txtAddress.setText("");
            txtPhone.setText("");
            txtEmail.setText("");
            txtBalance.setText("");

        } catch (IllegalArgumentException ex) {

            lblStatus.setText("Please enter a valid opening balance.");
        }
    }
}