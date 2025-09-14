package WordCounter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class WordCounterApp extends JFrame {

    private JTextArea textArea;
    private JLabel wordLabel, charLabel, paraLabel;

    public WordCounterApp() {
        setTitle("Word Counter");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));

        // Text area with scroll
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);

        // Button
        JButton countButton = new JButton("Count Words");

        // Labels for results
        wordLabel = new JLabel("Words: 0");
        charLabel = new JLabel("Characters: 0");
        paraLabel = new JLabel("Paragraphs: 0");

        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new GridLayout(3, 1));
        resultPanel.add(wordLabel);
        resultPanel.add(charLabel);
        resultPanel.add(paraLabel);

        // Add components
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(countButton, BorderLayout.SOUTH);
        panel.add(resultPanel, BorderLayout.EAST);

        // Button Action
        countButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                countWords();
            }
        });

        add(panel);
        setVisible(true);
    }

    private void countWords() {
        String text = textArea.getText().trim();

        // Count words
        String[] words = text.split("\\s+");
        int wordCount = (text.isEmpty()) ? 0 : words.length;

        // Count characters
        int charCount = text.length();

        // Count paragraphs
        String[] paragraphs = text.split("\\n+");
        int paraCount = (text.isEmpty()) ? 0 : paragraphs.length;

        // Update labels
        wordLabel.setText("Words: " + wordCount);
        charLabel.setText("Characters: " + charCount);
        paraLabel.setText("Paragraphs: " + paraCount);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WordCounterApp());
    }
}
