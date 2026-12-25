package banking;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CreateAccountUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtName;
	private JTextField txtAddress;
	private JTextField txtPhone;
	private JTextField txtEmail;
	private JTextField txtBalance;
	private JButton btnBack;
	private JButton btnCreate;
	private JLabel lblAccountValue;
	private JLabel lblStatus;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CreateAccountUI frame = new CreateAccountUI();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CreateAccountUI() {
		setTitle("Create New Account");
		setResizable(false);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 520, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblCreateNewAccount = new JLabel("Create New Account");
		lblCreateNewAccount.setHorizontalAlignment(SwingConstants.CENTER);
		lblCreateNewAccount.setFont(new Font("Lucida Grande", Font.BOLD, 22));
		lblCreateNewAccount.setBounds(40, 6, 440, 50);
		contentPane.add(lblCreateNewAccount);
		
		JLabel lblAccountNumber = new JLabel("Account Number:");
		lblAccountNumber.setBounds(40, 68, 131, 16);
		contentPane.add(lblAccountNumber);
		
		JLabel lblName = new JLabel("Name:");
		lblName.setBounds(40, 96, 131, 16);
		contentPane.add(lblName);
		
		txtName = new JTextField();
		txtName.setBounds(276, 91, 204, 26);
		contentPane.add(txtName);
		txtName.setColumns(10);
		
		JLabel lblAddress = new JLabel("Address:");
		lblAddress.setBounds(40, 124, 131, 16);
		contentPane.add(lblAddress);
		
		txtAddress = new JTextField();
		txtAddress.setColumns(10);
		txtAddress.setBounds(276, 119, 204, 26);
		contentPane.add(txtAddress);
		
		JLabel lblPhone = new JLabel("Phone Number:");
		lblPhone.setBounds(40, 152, 131, 16);
		contentPane.add(lblPhone);
		
		txtPhone = new JTextField();
		txtPhone.setColumns(10);
		txtPhone.setBounds(276, 147, 204, 26);
		contentPane.add(txtPhone);
		
		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setBounds(40, 180, 131, 16);
		contentPane.add(lblEmail);
		
		txtEmail = new JTextField();
		txtEmail.setColumns(10);
		txtEmail.setBounds(276, 175, 204, 26);
		contentPane.add(txtEmail);
		
		JLabel lblBalance = new JLabel("Opening Balance ($):");
		lblBalance.setBounds(40, 208, 131, 16);
		contentPane.add(lblBalance);
		
		txtBalance = new JTextField();
		txtBalance.setColumns(10);
		txtBalance.setBounds(276, 203, 204, 26);
		contentPane.add(txtBalance);
		
		lblAccountValue = new JLabel("Auto-generated");
		lblAccountValue.setBounds(307, 68, 131, 16);
		contentPane.add(lblAccountValue);
		
		btnCreate = new JButton("Create Account");
		btnCreate.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnCreate.setBounds(40, 229, 210, 40);
		contentPane.add(btnCreate);
		
		btnBack = new JButton("Back");
		btnBack.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnBack.setBounds(270, 229, 210, 40);
		contentPane.add(btnBack);
		
		lblStatus = new JLabel("");
		lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
		lblStatus.setBounds(78, 270, 360, 16);
		contentPane.add(lblStatus);

	}
	public void connectBack(MainMenuUI mainMenu) {

	    btnBack.addActionListener(new BackHandler(this, mainMenu));

	    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

	    addWindowListener(new WindowCloseHandler(this, mainMenu));
	}
	public void connectAccount(BankSystem bank) {
	    btnCreate.addActionListener(new CreateAccountHandler(bank, txtName, txtAddress, txtPhone, txtEmail, txtBalance, lblAccountValue, lblStatus));
	}
}
