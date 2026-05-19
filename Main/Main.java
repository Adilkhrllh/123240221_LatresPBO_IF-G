package Main;

import View.LoginView;
import javax.swing.*;

// Titik awal program (langsung buka LoginView)
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}
