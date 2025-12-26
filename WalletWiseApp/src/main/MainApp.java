package main;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;
import ui.auth.LoginForm;

public class MainApp {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {}

        new LoginForm().setVisible(true);
    }
}
