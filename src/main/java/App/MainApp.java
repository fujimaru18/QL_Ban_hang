package App;

import View.LoginView;
import View.Menu;

public class MainApp {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
           new LoginView().setVisible(true);
        });
    }
}
