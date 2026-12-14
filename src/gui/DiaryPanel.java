package gui;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class DiaryPanel extends JPanel {

    private JTextArea diaryArea;
    private JLabel wordCount;

    public DiaryPanel() {

        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);

        diaryArea = new JTextArea(6, 80);

        diaryArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        diaryArea.setLineWrap(true);
        diaryArea.setWrapStyleWord(true);

        diaryArea.setBorder(BorderFactory.createEmptyBorder(
                12, 12, 12, 12));

        JScrollPane scroll = new JScrollPane(diaryArea);

        // Tall enough for ~6 rows and stretches to full card width
        scroll.setPreferredSize(new Dimension(0, 115));
        scroll.setMinimumSize(new Dimension(0, 80));

        wordCount = new JLabel("Words: 0");
        wordCount.setFont(new Font("Segoe UI", Font.BOLD, 13));

        add(scroll, BorderLayout.CENTER);
        add(wordCount, BorderLayout.SOUTH);

        diaryArea.getDocument().addDocumentListener(
            new DocumentListener() {

                public void insertUpdate(DocumentEvent e) {
                    updateCount();
                }

                public void removeUpdate(DocumentEvent e) {
                    updateCount();
                }

                public void changedUpdate(DocumentEvent e) {
                    updateCount();
                }
            }
        );
    }

    private void updateCount() {

        String text = diaryArea.getText().trim();
        int count = 0;

        if (!text.isEmpty()) {
            count = text.split("\\s+").length;
        }

        wordCount.setText("Words: " + count);
    }

    public String getDiary() {
        return diaryArea.getText().trim();
    }

    public void clearDiary() {
        diaryArea.setText("");
    }

    public void setDiary(String text) {
        diaryArea.setText(text);
    }
}
