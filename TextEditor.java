import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TextEditor extends JFrame {

    private JTextPane textPane;
    private UndoRedoManager manager;

    public TextEditor() {

        setTitle("Advanced Text Editor");

        setSize(900, 600);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        manager = new UndoRedoManager();

        textPane = new JTextPane();

        textPane.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        16));

        JScrollPane scroll =
                new JScrollPane(textPane);

        add(scroll);

        createMenu();

        textPane.addKeyListener(new KeyAdapter() {

            public void keyReleased(KeyEvent e) {

                manager.saveState(textPane.getText());

                SyntaxHighlighter.highlight(textPane);
            }
        });

        setVisible(true);
    }

    private void createMenu() {

        JMenuBar bar = new JMenuBar();

        JMenu file = new JMenu("File");

        JMenuItem newFile =
                new JMenuItem("New");

        JMenuItem open =
                new JMenuItem("Open");

        JMenuItem save =
                new JMenuItem("Save");

        file.add(newFile);
        file.add(open);
        file.add(save);

        JMenu edit = new JMenu("Edit");

        JMenuItem undo =
                new JMenuItem("Undo");

        JMenuItem redo =
                new JMenuItem("Redo");

        JMenuItem search =
                new JMenuItem("Search");

        JMenu format = new JMenu("Format");

        JMenuItem changeFont = new JMenuItem("Change Font");
        JMenuItem increaseFont = new JMenuItem("Increase Size");
        JMenuItem decreaseFont = new JMenuItem("Decrease Size");

        format.add(changeFont);
        format.add(increaseFont);
        format.add(decreaseFont);

        edit.add(undo);
        edit.add(redo);
        edit.add(search);

        JMenu theme = new JMenu("Theme");

        JMenuItem dark =
                new JMenuItem("Dark");

        JMenuItem light =
                new JMenuItem("Light");

        theme.add(dark);
        theme.add(light);

        bar.add(file);
        bar.add(edit);
        bar.add(theme);
        bar.add(format);

        setJMenuBar(bar);

        newFile.addActionListener(
                e -> textPane.setText(""));

        open.addActionListener(
                e -> textPane.setText(
                        FileManager.openFile()));

        save.addActionListener(
                e -> FileManager.saveFile(
                        textPane.getText()));

        undo.addActionListener(
                e -> textPane.setText(
                        manager.undo()));

        redo.addActionListener(
                e -> textPane.setText(
                        manager.redo()));

        changeFont.addActionListener(e ->
                FontManager.changeFont(textPane));

        increaseFont.addActionListener(e ->
                FontManager.increaseSize(textPane));

        decreaseFont.addActionListener(e ->
                FontManager.decreaseSize(textPane));

        search.addActionListener(e -> {

            String word =
                    JOptionPane.showInputDialog(
                            "Enter Text");

            if (textPane.getText().contains(word)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Found");
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Not Found");
            }
        });

        dark.addActionListener(
                e -> ThemeManager.darkTheme(textPane));

        light.addActionListener(
                e -> ThemeManager.lightTheme(textPane));
    }
}