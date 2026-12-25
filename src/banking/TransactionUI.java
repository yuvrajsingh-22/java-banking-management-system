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

public class TransactionUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtAccountNumber;
	private JTextField txtAmount;
	private JButton btnBack;
	private JLabel lblHeading;
	private JLabel lblNameValue;
	private JLabel lblBalanceValue;
	private JLabel lblStatus;
	private JButton btnSearch;
	private JButton btnConfirm;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TransactionUI frame = new TransactionUI();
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
	public TransactionUI() {
		setTitle("Account Transaction");
		setResizable(false);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 520, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblHeading = new JLabel("Account Transaction");
		lblHeading.setBounds(36, 6, 440, 50);
		lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeading.setFont(new Font("Lucida Grande", Font.BOLD, 22));
		contentPane.add(lblHeading);
		
		JLabel lblAccountNumber = new JLabel("Account Number:");
		lblAccountNumber.setBounds(36, 68, 115, 16);
		contentPane.add(lblAccountNumber);
		
		txtAccountNumber = new JTextField();
		txtAccountNumber.setBounds(149, 63, 274, 26);
		txtAccountNumber.setColumns(10);
		contentPane.add(txtAccountNumber);
		
		btnSearch = new JButton("Search");
		btnSearch.setBounds(422, 60, 78, 34);
		btnSearch.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		contentPane.add(btnSearch);
		
		JLabel lblName = new JLabel("Account Name:");
		lblName.setBounds(36, 110, 115, 16);
		contentPane.add(lblName);
		
		lblNameValue = new JLabel("Not selected");
		lblNameValue.setBounds(265, 110, 115, 16);
		contentPane.add(lblNameValue);
		
		JLabel lblBalance = new JLabel("Current Balance ($):");
		lblBalance.setBounds(36, 138, 139, 16);
		contentPane.add(lblBalance);
		
		lblBalanceValue = new JLabel("0.00");
		lblBalanceValue.setBounds(265, 138, 115, 16);
		contentPane.add(lblBalanceValue);
		
		JLabel lblAmount = new JLabel("Amount ($):");
		lblAmount.setBounds(36, 166, 139, 16);
		contentPane.add(lblAmount);
		
		txtAmount = new JTextField();
		txtAmount.setBounds(262, 161, 195, 26);
		txtAmount.setColumns(10);
		contentPane.add(txtAmount);
		
		btnBack = new JButton("Back");
		btnBack.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnBack.setBounds(266, 217, 210, 40);
		contentPane.add(btnBack);
		
		btnConfirm = new JButton("Confirm Transaction");
		btnConfirm.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnConfirm.setBounds(36, 217, 210, 40);
		contentPane.add(btnConfirm);
		
		lblStatus = new JLabel("");
		lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
		lblStatus.setBounds(76, 270, 360, 16);
		contentPane.add(lblStatus);

	}
	public void connectBack(MainMenuUI mainMenu) {

	    btnBack.addActionListener(new BackHandler(this, mainMenu));

	    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

	    addWindowListener(new WindowCloseHandler(this, mainMenu));
	}
	public void connectTransaction(BankSystem bank,
	        String operation, MainMenuUI mainMenu) {

	    lblHeading.setText(operation);
	    btnConfirm.setText(operation);

	    btnConfirm.setEnabled(false);

	    btnSearch.addActionListener(new AccountSearchHandler(
	            bank, txtAccountNumber, lblNameValue,
	            lblBalanceValue, lblStatus, btnConfirm));

	    btnConfirm.addActionListener(new TransactionHandler(
	            bank, operation, txtAccountNumber,
	            txtAmount, lblStatus,
	            new BackHandler(this, mainMenu)));
	}
	
}
