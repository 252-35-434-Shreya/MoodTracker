package gui;

import javax.swing.*;
import java.awt.*;

public class MoodPanel extends JPanel {

    private JRadioButton happy;
    private JRadioButton sad;
    private JRadioButton calm;
    private JRadioButton angry;

    public MoodPanel() {

        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 5));
        setBackground(Color.WHITE);

        happy = new JRadioButton("😊 Happy");
        sad = new JRadioButton("😢 Sad");
        calm = new JRadioButton("😌 Calm");
        angry = new JRadioButton("😠 Angry");

        ButtonGroup group = new ButtonGroup();

        group.add(happy);
        group.add(sad);
        group.add(calm);
        group.add(angry);

        styleMood(happy, new Color(255, 241, 184));
        styleMood(sad, new Color(210, 229, 255));
        styleMood(calm, new Color(204, 241, 228));
        styleMood(angry, new Color(255, 215, 215));

        add(happy);
        add(sad);
        add(calm);
        add(angry);
    }

    private void styleMood(JRadioButton button, Color color) {

        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(
                5, 16, 5, 16));
    }

    public String getMood() {

        if (happy.isSelected()) return "Happy";
        if (sad.isSelected()) return "Sad";
        if (calm.isSelected()) return "Calm";
        if (angry.isSelected()) return "Angry";

        return "";
    }

    public void clearMood() {

        happy.setSelected(false);
        sad.setSelected(false);
        calm.setSelected(false);
        angry.setSelected(false);
    }
}
