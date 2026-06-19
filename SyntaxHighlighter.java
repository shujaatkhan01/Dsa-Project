import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.util.HashMap;

public class SyntaxHighlighter {

    public static void highlight(JTextPane pane) {

        String text = pane.getText();

        StyledDocument doc = pane.getStyledDocument();

        Style defaultStyle =
                StyleContext.getDefaultStyleContext()
                        .getStyle(StyleContext.DEFAULT_STYLE);

        if (ThemeManager.darkMode) {
            StyleConstants.setForeground(defaultStyle, Color.WHITE);
        } else {
            StyleConstants.setForeground(defaultStyle, Color.BLACK);
        }
        doc.setCharacterAttributes(
                0,
                text.length(),
                defaultStyle,
                true);

        HashMap<String, Color> keywords =
                KeywordColors.getKeywords();

        for (String word : keywords.keySet()) {

            Style style =
                    pane.addStyle(word, null);

            StyleConstants.setForeground(
                    style,
                    keywords.get(word));

            int index = text.indexOf(word);

            while (index >= 0) {

                doc.setCharacterAttributes(
                        index,
                        word.length(),
                        style,
                        true);

                index =
                        text.indexOf(word,
                                index + word.length());
            }
        }
    }
}