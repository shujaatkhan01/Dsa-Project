import javax.swing.*;
import java.awt.*;

public class ThemeManager {

    public static boolean darkMode = false;

    public static void darkTheme(JTextPane area) {
        darkMode = true;
        area.setBackground(Color.BLACK);
        area.setForeground(Color.WHITE);
    }

    public static void lightTheme(JTextPane area) {
        darkMode = false;
        area.setBackground(Color.WHITE);
        area.setForeground(Color.BLACK);
    }
}