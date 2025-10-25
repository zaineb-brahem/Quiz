package main;

import javax.swing.SwingUtilities;
import interfaces.LoginGui;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginGui().setVisible(true);
        });
    }
}
