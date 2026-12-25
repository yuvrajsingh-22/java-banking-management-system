package banking;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;

public class WindowCloseHandler extends WindowAdapter {

    private JFrame currentWindow;
    private MainMenuUI mainMenu;

    public WindowCloseHandler(JFrame currentWindow,
            MainMenuUI mainMenu) {

        this.currentWindow = currentWindow;
        this.mainMenu = mainMenu;
    }

    public void windowClosing(WindowEvent e) {

        if (currentWindow == mainMenu) {

            SaveExitHandler handler =
                    new SaveExitHandler(mainMenu);

            handler.saveAndExit();

        } else {

            BackHandler handler =
                    new BackHandler(currentWindow, mainMenu);

            handler.goBack();
        }
    }
}