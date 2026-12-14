package gui;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

import service.DiaryManager;
import model.DiaryEntry;

public class MoodTrackerFrame extends JFrame {

    private MoodPanel moodPanel;
    private DiaryPanel diaryPanel;
    private HistoryPanel historyPanel;
    private DiaryManager manager;

    private JLabel entriesLabel;
    private JLabel happyLabel;
    private JLabel sadLabel;
    private JLabel calmLabel;
    private JLabel angryLabel;

    private Color purple = new Color(112, 78, 155);
    private Color lightPurple = new Color(246, 241, 252);
    private Color darkText = new Color(65, 55, 80);

    public MoodTrackerFrame() {

        manager = new DiaryManager();

        setTitle("Mood Tracker & Daily Diary");
        setSize(1280, 740);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(lightPurple);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);

        updateDashboard();
        setVisible(true);
    }

    private JPanel createHeader() {

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(purple);
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("My Mood Tracker");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        String date = new SimpleDateFormat("EEEE, dd MMMM yyyy").format(new Date());

        JLabel dateLabel = new JLabel(date);
        dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        dateLabel.setForeground(Color.WHITE);
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcome = new JLabel("Welcome to Your Personal Space");
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        welcome.setForeground(new Color(235, 225, 250));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(dateLabel);
        header.add(Box.createVerticalStrut(4));
        header.add(welcome);

        return header;
    }

    private JPanel createMainContent() {

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(lightPurple);
        content.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // Mood selection
        JPanel moodCard = createCard("How are you feeling today?");
        moodPanel = new MoodPanel();
        moodCard.add(moodPanel, BorderLayout.CENTER);
        moodCard.setPreferredSize(new Dimension(1150, 85));

        // Diary writing
        JPanel diaryCard = createCard("Write About Your Day");
        diaryPanel = new DiaryPanel();
        diaryCard.add(diaryPanel, BorderLayout.CENTER);
        diaryCard.setPreferredSize(new Dimension(1150, 150));

        // Daily statistics
        JPanel summaryCard = createCard("Your Daily Summary");

        JPanel stats = new JPanel(new GridLayout(1, 5, 10, 10));
        stats.setBackground(Color.WHITE);

        entriesLabel = new JLabel();
        happyLabel = new JLabel();
        sadLabel = new JLabel();
        calmLabel = new JLabel();
        angryLabel = new JLabel();

        styleStat(entriesLabel, new Color(235, 226, 249));
        styleStat(happyLabel, new Color(255, 241, 184));
        styleStat(sadLabel, new Color(210, 229, 255));
        styleStat(calmLabel, new Color(204, 241, 228));
        styleStat(angryLabel, new Color(255, 215, 215));

        stats.add(entriesLabel);
        stats.add(happyLabel);
        stats.add(sadLabel);
        stats.add(calmLabel);
        stats.add(angryLabel);

        summaryCard.add(stats, BorderLayout.CENTER);
        summaryCard.setPreferredSize(new Dimension(1150, 90));

        // History
        JPanel historyCard = createCard("Previous Diary Entries");
        historyPanel = new HistoryPanel();
        historyCard.add(historyPanel, BorderLayout.CENTER);
        historyCard.setPreferredSize(new Dimension(1150, 165));

        // All 4 buttons in 1 line
        JPanel bottomButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        bottomButtons.setBackground(lightPurple);
        bottomButtons.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton saveButton = createButton("Save Entry", new Color(145, 105, 185));
        saveButton.setForeground(Color.WHITE);

        JButton clearButton = createButton("Clear", new Color(255, 215, 215));
        JButton editButton = createButton("Edit Entry", new Color(220, 210, 240));
        JButton deleteButton = createButton("Delete Entry", new Color(255, 220, 220));

        bottomButtons.add(saveButton);
        bottomButtons.add(clearButton);
        bottomButtons.add(editButton);
        bottomButtons.add(deleteButton);

        // Add all sections
        content.add(moodCard);
        content.add(Box.createVerticalStrut(8));
        content.add(diaryCard);
        content.add(Box.createVerticalStrut(8));
        content.add(summaryCard);
        content.add(Box.createVerticalStrut(8));
        content.add(historyCard);
        content.add(Box.createVerticalStrut(8));
        content.add(bottomButtons);

        // Button actions
        saveButton.addActionListener(e -> saveEntry());
        clearButton.addActionListener(e -> clearFields());
        editButton.addActionListener(e -> editEntry());
        deleteButton.addActionListener(e -> deleteEntry());
        historyPanel.getFilter().addActionListener(e -> updateDashboard());

        return content;
    }

    private JPanel createCard(String title) {

        JPanel card = new JPanel(new BorderLayout(8, 6));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 215, 238), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 15));
        heading.setForeground(purple);

        card.add(heading, BorderLayout.NORTH);
        card.setPreferredSize(new Dimension(1150, 120));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        return card;
    }

    private void styleStat(JLabel label, Color color) {

        label.setOpaque(true);
        label.setBackground(color);
        label.setForeground(darkText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(darkText);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void saveEntry() {

        String mood = moodPanel.getMood();
        String diary = diaryPanel.getDiary();

        if (mood.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select your mood.");
            return;
        }

        if (diary.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please write something about your day.");
            return;
        }

        manager.addEntry(mood, diary);
        JOptionPane.showMessageDialog(this, "Your diary entry has been saved!");

        clearFields();
        updateDashboard();
    }

    private void clearFields() {
        moodPanel.clearMood();
        diaryPanel.clearDiary();
    }

    private void editEntry() {

        int index = historyPanel.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Please select an entry to edit.");
            return;
        }

        DiaryEntry entry = manager.getHistory().get(index);
        String newDiary = JOptionPane.showInputDialog(this, "Edit your diary:", entry.getDiary());

        if (newDiary != null && !newDiary.trim().isEmpty()) {
            manager.editEntry(index, newDiary.trim());
            updateDashboard();
        }
    }

    private void deleteEntry() {

        int index = historyPanel.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Please select an entry to delete.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this entry?", "Delete Entry", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            manager.deleteEntry(index);
            updateDashboard();
        }
    }

    private void updateDashboard() {

        historyPanel.showHistory(manager.getHistory());

        entriesLabel.setText("Entries Today: " + manager.todayCount());
        happyLabel.setText("Happy: " + manager.countMood("Happy"));
        sadLabel.setText("Sad: " + manager.countMood("Sad"));
        calmLabel.setText("Calm: " + manager.countMood("Calm"));
        angryLabel.setText("Angry: " + manager.countMood("Angry"));
    }
}
