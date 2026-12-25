package banking;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MainMenuHandler implements ActionListener {

    private String operation;
    private MainMenuUI mainMenu;

    public MainMenuHandler(String operation, MainMenuUI mainMenu) {
        this.operation = operation;
        this.mainMenu = mainMenu;
    }

    public void actionPerformed(ActionEvent e) {

        if (operation.equals("Create Account")) {

            CreateAccountUI window = new CreateAccountUI();
            window.connectBack(mainMenu);
            window.connectAccount(mainMenu.getBank());
            window.setVisible(true);

        } else if (operation.equals("Find Account")) {

            FindAccountUI window = new FindAccountUI();
            window.connectBack(mainMenu);
            window.connectAccount(mainMenu.getBank());
            window.setVisible(true);

        } else if (operation.equals("Deposit Money")
                || operation.equals("Withdraw Money")) {

            TransactionUI window = new TransactionUI();
            window.connectBack(mainMenu);
            window.connectTransaction(mainMenu.getBank(),
                    operation, mainMenu);
            window.setTitle(operation);
            window.setVisible(true);

        } else if (operation.equals("View All Accounts")) {

            ViewAllAccountsUI window = new ViewAllAccountsUI();
            window.connectBack(mainMenu);
            window.showAccounts(mainMenu.getBank());
            window.setVisible(true);

        } else if (operation.equals("Close Account")) {

            CloseAccountUI window = new CloseAccountUI();
            window.connectBack(mainMenu);
            window.connectAccount(mainMenu.getBank());
            window.setVisible(true);

        } else {
            return;
        }

        mainMenu.setVisible(false);
    }
}
