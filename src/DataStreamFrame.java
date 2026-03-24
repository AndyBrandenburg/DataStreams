import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Arrays;
import java.util.stream.Stream;
import java.util.List;

public class DataStreamFrame extends JFrame {
    JTextArea originalTextArea = new JTextArea(30, 40);
    JScrollPane originalScroller = new JScrollPane(originalTextArea);
    JTextArea filteredTextArea = new JTextArea(30, 40);
    JScrollPane filteredScroller = new JScrollPane(filteredTextArea);


    public DataStreamFrame() {
        setTitle("Data Stream Frame");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame on the screen

        //Title Panel//
        JPanel titlePnl = new JPanel();
        JLabel titleLbl = new JLabel("Data Stream Frame");
        titleLbl.setHorizontalTextPosition(JLabel.CENTER);
        titleLbl.setVerticalTextPosition(JLabel.BOTTOM);
        titleLbl.setFont(titleLbl.getFont().deriveFont(24f));
        titlePnl.add(titleLbl);
        add(titlePnl, BorderLayout.NORTH);


        //Search Panel//
        JPanel searchPnl = new JPanel();
        JLabel searchLbl = new JLabel("Search:");
        JTextField searchTF = new JTextField(20);
        searchPnl.add(searchLbl);
        searchPnl.add(searchTF);




        //Text Panel//
        JPanel textPnl = new JPanel();
        originalTextArea.setEditable(false);
        filteredTextArea.setEditable(false);

        textPnl.add(originalScroller, BorderLayout.WEST);
        textPnl.add(filteredScroller, BorderLayout.EAST);

        //Center Panel//

        JPanel CenterPnl = new JPanel();
        CenterPnl.setLayout(new BorderLayout());
        CenterPnl.add(searchPnl, BorderLayout.NORTH);
        CenterPnl.add(textPnl, BorderLayout.CENTER);
        add(CenterPnl, BorderLayout.CENTER);

        //Button Panel//
        JPanel buttonPnl = new JPanel();
        buttonPnl.setLayout(new GridLayout(1, 3));

        JButton fileBtn = new JButton("Select File");
        fileBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            File selectedFile;
            if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = fileChooser.getSelectedFile();
                originalTextArea.setText("");
                try (Stream<String> lines = java.nio.file.Files.lines(selectedFile.toPath())) {
                    lines.forEach(line -> originalTextArea.append(line + "\n"));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error reading file: " + ex.getMessage());
                }
            }

        });
        buttonPnl.add(fileBtn);
        JButton filterBtn = new JButton("Filter");
        buttonPnl.add(filterBtn);
        filterBtn.addActionListener(e -> {
            String searchTerm = searchTF.getText().toLowerCase();

            // Convert the text area into a Stream of lines
            List<String> filtered = Arrays.stream(originalTextArea.getText().split("\n"))
                    .filter(line -> line.toLowerCase().contains(searchTerm))
                    .toList();

            // Display results
            filteredTextArea.setText(String.join("\n", filtered));
        });



        JButton quitBtn = new JButton("Quit");
        buttonPnl.add(quitBtn);
        add(buttonPnl, BorderLayout.SOUTH);

        quitBtn.addActionListener(q -> {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?");
            if (response == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DataStreamFrame frame = new DataStreamFrame();
            frame.setVisible(true);
        });
    }
}