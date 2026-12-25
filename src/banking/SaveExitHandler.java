package banking;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.io.IOException;

public class SaveExitHandler implements ActionListener {

    private MainMenuUI mainMenu;

    public SaveExitHandler(MainMenuUI mainMenu) {
        this.mainMenu = mainMenu;
    }

    public void actionPerformed(ActionEvent e) {
        saveAndExit();
    }

    public void saveAndExit() {

        try {

            BankStorage.save(mainMenu.getBank());

            System.out.println("Accounts saved successfully.");

            mainMenu.dispose();

        } catch (IOException ex) {

            System.out.println("Unable to save accounts.");
        }
    }
}