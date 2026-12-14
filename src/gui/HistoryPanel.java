package gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import model.DiaryEntry;

public class HistoryPanel extends JPanel {

    private DefaultListModel<String> listModel;
    private JList<String> historyList;
    private JComboBox<String> filter;
    private ArrayList<Integer> displayedIndexes;

    public HistoryPanel() {

        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);

        displayedIndexes = new ArrayList<Integer>();

        filter = new JComboBox<String>(
            new String[]{"All", "Happy", "Sad", "Calm", "Angry"}
        );

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBackground(Color.WHITE);

        JLabel label = new JLabel("Filter by Mood:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));

        filter.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        top.add(label);
        top.add(filter);

        listModel = new DefaultListModel<String>();

        historyList = new JList<String>(listModel);
        historyList.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        historyList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        historyList.setFixedCellHeight(26);

        JScrollPane scroll = new JScrollPane(historyList);

        // Tall enough for ~5 entries and stretches to full card width
        scroll.setPreferredSize(new Dimension(0, 55));
        scroll.setMinimumSize(new Dimension(0, 55));

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    public void showHistory(ArrayList<DiaryEntry> entries) {

        listModel.clear();
        displayedIndexes.clear();

        String selectedMood = (String) filter.getSelectedItem();

        for (int i = 0; i < entries.size(); i++) {

            DiaryEntry entry = entries.get(i);

            if (selectedMood.equals("All") ||
                entry.getMood().equals(selectedMood)) {

                listModel.addElement(entry.toString());
                displayedIndexes.add(i);
            }
        }
    }

    public int getSelectedIndex() {

        int selected = historyList.getSelectedIndex();

        if (selected == -1) {
            return -1;
        }

        return displayedIndexes.get(selected);
    }

    public JComboBox<String> getFilter() {
        return filter;
    }
}
