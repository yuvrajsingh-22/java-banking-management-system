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
import javax.swing.JTextArea;

public class FindAccountUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtAccountNumber;
	private JButton btnBack;
	private JButton btnSearch;
	private JTextArea txtResult;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FindAccountUI frame = new FindAccountUI();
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
	public FindAccountUI() {
		setResizable(false);
		setTitle("Find Account");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 520, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblHeading = new JLabel("Find Account");
		lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeading.setFont(new Font("Lucida Grande", Font.BOLD, 22));
		lblHeading.setBounds(36, 6, 440, 50);
		contentPane.add(lblHeading);
		
		JLabel lblAccountNumber = new JLabel("Account Number:");
		lblAccountNumber.setBounds(36, 68, 115, 16);
		contentPane.add(lblAccountNumber);
		
		txtAccountNumber = new JTextField();
		txtAccountNumber.setColumns(10);
		txtAccountNumber.setBounds(150, 63, 274, 26);
		contentPane.add(txtAccountNumber);
		
		btnSearch = new JButton("Search");
		btnSearch.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnSearch.setBounds(423, 60, 78, 34);
		contentPane.add(btnSearch);
		
		txtResult = new JTextArea();
		txtResult.setEditable(false);
		txtResult.setBounds(36, 96, 465, 146);
		contentPane.add(txtResult);
		
		btnBack = new JButton("Back");
		btnBack.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnBack.setBounds(150, 246, 210, 40);
		contentPane.add(btnBack);

	}
	public void connectBack(MainMenuUI mainMenu) {

	    btnBack.addActionListener(new BackHandler(this, mainMenu));

	    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

	    addWindowListener(new WindowCloseHandler(this, mainMenu));
	}
	public void connectAccount(BankSystem bank) {
	    btnSearch.addActionListener(new FindAccountHandler(bank, txtAccountNumber, txtResult));
	}
}
