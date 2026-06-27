package utilities;

import org.example.Fenetre;
import javax.swing.*;
public class Alert {
    public static void error(String title, String message, Fenetre fenetre){
        JOptionPane.showMessageDialog(fenetre, message, title, JOptionPane.ERROR_MESSAGE);
    }

    public static void information(String title, String message, Fenetre fenetre){
        JOptionPane.showMessageDialog(fenetre, message, title, JOptionPane.INFORMATION_MESSAGE);
    }
}
