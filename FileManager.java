import java.io.*;
import javax.swing.*;

public class FileManager {

    public static void saveFile(String content) {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
            try (BufferedWriter writer =
                         new BufferedWriter(
                                 new FileWriter(chooser.getSelectedFile()))) {

                writer.write(content);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Error Saving File");
            }
        }
    }

    public static String openFile() {

        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(null)
                == JFileChooser.APPROVE_OPTION) {

            StringBuilder text = new StringBuilder();

            try (BufferedReader reader =
                         new BufferedReader(
                                 new FileReader(
                                         chooser.getSelectedFile()))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    text.append(line).append("\n");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Error Opening File");
            }

            return text.toString();
        }

        return "";
    }
}