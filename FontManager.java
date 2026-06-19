import javax.swing.*;
import java.awt.*;

public class FontManager {

    public static void changeFont(JTextPane textPane) {

        String[] fonts =
                GraphicsEnvironment
                        .getLocalGraphicsEnvironment()
                        .getAvailableFontFamilyNames();

        String selected =
                (String) JOptionPane.showInputDialog(
                        null,
                        "Choose Font",
                        "Font Selection",
                        JOptionPane.PLAIN_MESSAGE,
                        null,
                        fonts,
                        fonts[0]);

        if(selected != null) {

            Font current = textPane.getFont();

            textPane.setFont(
                    new Font(
                            selected,
                            current.getStyle(),
                            current.getSize()));
        }
    }

    public static void increaseSize(JTextPane pane) {

        Font f = pane.getFont();

        pane.setFont(
                new Font(
                        f.getName(),
                        f.getStyle(),
                        f.getSize()+2));
    }

    public static void decreaseSize(JTextPane pane) {

        Font f = pane.getFont();

        pane.setFont(
                new Font(
                        f.getName(),
                        f.getStyle(),
                        Math.max(8, f.getSize()-2)));
    }
}