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
import java.awt.Color;

public class CloseAccountUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtAccountNumber;
	private JButton btnBack;
	private JLabel lblNameValue;
	private JLabel lblBalanceValue;
	private JLabel lblStatus;
	private JButton btnSearch;
	private JButton btnClose;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CloseAccountUI frame = new CloseAccountUI();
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
	public CloseAccountUI() {
		setResizable(false);
		setTitle("Close Account");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 520, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblHeading = new JLabel("Close Account");
		lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeading.setFont(new Font("Lucida Grande", Font.BOLD, 22));
		lblHeading.setBounds(40, 6, 440, 50);
		contentPane.add(lblHeading);
		
		JLabel lblAccountNumber = new JLabel("Account Number:");
		lblAccountNumber.setBounds(40, 68, 115, 16);
		contentPane.add(lblAccountNumber);
		
		txtAccountNumber = new JTextField();
		txtAccountNumber.setColumns(10);
		txtAccountNumber.setBounds(153, 63, 274, 26);
		contentPane.add(txtAccountNumber);
		
		btnSearch = new JButton("Search");
		btnSearch.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnSearch.setBounds(425, 60, 78, 34);
		contentPane.add(btnSearch);
		
		JLabel lblName = new JLabel("Account Name:");
		lblName.setBounds(40, 119, 115, 16);
		contentPane.add(lblName);
		
		lblNameValue = new JLabel("Not selected");
		lblNameValue.setBounds(244, 119, 115, 16);
		contentPane.add(lblNameValue);
		
		JLabel lblBalance = new JLabel("Current Balance ($):");
		lblBalance.setBounds(40, 147, 139, 16);
		contentPane.add(lblBalance);
		
		lblBalanceValue = new JLabel("0.00");
		lblBalanceValue.setBounds(244, 147, 115, 16);
		contentPane.add(lblBalanceValue);
		
		JLabel lblWarning = new JLabel("Closing an account will permanently remove it.");
		lblWarning.setForeground(Color.RED);
		lblWarning.setBounds(119, 189, 308, 16);
		contentPane.add(lblWarning);
		
		btnBack = new JButton("Back");
		btnBack.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnBack.setBounds(293, 224, 210, 40);
		contentPane.add(btnBack);
		
		btnClose = new JButton("Close Account");
		btnClose.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnClose.setBounds(40, 224, 210, 40);
		contentPane.add(btnClose);
		
		lblStatus = new JLabel("");
		lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
		lblStatus.setBounds(74, 270, 360, 16);
		contentPane.add(lblStatus);

	}
	public void connectBack(MainMenuUI mainMenu) {

	    btnBack.addActionListener(new BackHandler(this, mainMenu));

	    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

	    addWindowListener(new WindowCloseHandler(this, mainMenu));
	}
	public void connectAccount(BankSystem bank) {

	    btnClose.setEnabled(false);

	    btnSearch.addActionListener(new AccountSearchHandler(
	            bank, txtAccountNumber, lblNameValue,
	            lblBalanceValue, lblStatus, btnClose));

	    btnClose.addActionListener(new CloseAccountHandler(
	            bank, txtAccountNumber, lblStatus,
	            lblNameValue, lblBalanceValue, btnClose));
	}
}
