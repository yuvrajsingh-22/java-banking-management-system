package banking;

import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BackHandler implements ActionListener {

    private JFrame currentWindow;
    private JFrame mainMenu;

    public BackHandler(JFrame currentWindow, JFrame mainMenu) {
        this.currentWindow = currentWindow;
        this.mainMenu = mainMenu;
    }

    public void actionPerformed(ActionEvent e) {
        goBack();
    }

    public void goBack() {
        currentWindow.dispose();
        mainMenu.setVisible(true);
    }
}