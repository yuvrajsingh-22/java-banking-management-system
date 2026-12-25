package banking;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ViewAllAccountsUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tblAccounts;
	private JButton btnBack;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ViewAllAccountsUI frame = new ViewAllAccountsUI();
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
	public ViewAllAccountsUI() {
		setTitle("View All Accounts");
		setResizable(false);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 520, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblHeading = new JLabel("View All Accounts");
		lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeading.setFont(new Font("Lucida Grande", Font.BOLD, 22));
		lblHeading.setBounds(36, 6, 440, 50);
		contentPane.add(lblHeading);
		
		btnBack = new JButton("Back");
		btnBack.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnBack.setBounds(159, 246, 210, 40);
		contentPane.add(btnBack);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(36, 68, 440, 166);
		contentPane.add(scrollPane);
		
		tblAccounts = new JTable();
		tblAccounts.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Account Number", "Name", "Balance ($)"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, false, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tblAccounts.getColumnModel().getColumn(0).setPreferredWidth(235);
		tblAccounts.getColumnModel().getColumn(1).setPreferredWidth(210);
		tblAccounts.getColumnModel().getColumn(2).setPreferredWidth(215);
		tblAccounts.setFont(new Font("Lucida Grande", Font.PLAIN, 13));
		scrollPane.setViewportView(tblAccounts);

	}
	public void connectBack(MainMenuUI mainMenu) {

	    btnBack.addActionListener(new BackHandler(this, mainMenu));

	    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

	    addWindowListener(new WindowCloseHandler(this, mainMenu));
	}
	public void showAccounts(BankSystem bank) {

	    DefaultTableModel model =
	            (DefaultTableModel) tblAccounts.getModel();

	    model.setRowCount(0);

	    for (int i = 0; i < bank.getAccounts().size(); i++) {

	        BankAccount account = bank.getAccounts().get(i);

	        model.addRow(new Object[] {
	            account.getAccountNumber(),
	            account.getName(),
	            account.getBalance()
	        });
	    }
	}
}
