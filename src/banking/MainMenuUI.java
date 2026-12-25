package banking;

import java.awt.EventQueue;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.io.*;

public class MainMenuUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private BankSystem bank = new BankSystem();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainMenuUI frame = new MainMenuUI();

					try {
					    frame.bank = BankStorage.load();
					} catch (FileNotFoundException ex) {
					    System.out.println("Saved account file could not be opened.");
					}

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
	public MainMenuUI() {
		setResizable(false);
		setTitle("Banking Management System");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		addWindowListener(new WindowCloseHandler(this, this));
		setBounds(100, 100, 520, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblHeading = new JLabel("Banking Management System");
		lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeading.setFont(new Font("Lucida Grande", Font.BOLD, 22));
		lblHeading.setBounds(34, 6, 440, 50);
		contentPane.add(lblHeading);
		
		JButton btnCreate = new JButton("Create Account");
		btnCreate.addActionListener(new MainMenuHandler("Create Account", this));
		btnCreate.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnCreate.setBounds(34, 68, 210, 40);
		contentPane.add(btnCreate);
		
		JButton btnFind = new JButton("Find Account");
		btnFind.addActionListener(new MainMenuHandler("Find Account", this));
		btnFind.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnFind.setBounds(264, 68, 210, 40);
		contentPane.add(btnFind);
		
		JButton btnDeposit = new JButton("Deposit Money");
		btnDeposit.addActionListener(new MainMenuHandler("Deposit Money", this));
		btnDeposit.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnDeposit.setBounds(34, 120, 210, 40);
		contentPane.add(btnDeposit);
		
		JButton btnWithdraw = new JButton("Withdraw Money");
		btnWithdraw.addActionListener(new MainMenuHandler("Withdraw Money", this));
		btnWithdraw.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnWithdraw.setBounds(264, 120, 210, 40);
		contentPane.add(btnWithdraw);
		
		JButton btnViewAll = new JButton("View All Accounts");
		btnViewAll.addActionListener(new MainMenuHandler("View All Accounts", this));
		btnViewAll.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnViewAll.setBounds(34, 172, 210, 40);
		contentPane.add(btnViewAll);
		
		JButton btnClose = new JButton("Close Account");
		btnClose.addActionListener(new MainMenuHandler("Close Account", this));
		btnClose.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnClose.setBounds(264, 172, 210, 40);
		contentPane.add(btnClose);
		
		JButton btnExit = new JButton("Save and Exit");
		btnExit.addActionListener(new SaveExitHandler(this));
		btnExit.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnExit.setBounds(145, 224, 210, 40);
		contentPane.add(btnExit);

	}
	public BankSystem getBank() {
	    return bank;
	}
}
