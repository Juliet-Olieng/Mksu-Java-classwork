package Swing;

import javax.swing.*;
import java.awt.*;

public class GFG {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Java Swing Example");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 245));

        Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 15);

        // ===== IMAGE =====
        ImageIcon icon = new ImageIcon(GFG.class.getResource("logo.png"));
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setBounds(190, 10, 120, 120);
        panel.add(imageLabel);

        // ===== LABEL =====
        JLabel label1 = new JLabel("Select Language");
        label1.setBounds(160, 140, 200, 30);
        label1.setFont(labelFont);
        panel.add(label1);

        // ===== CHECKBOXES =====
        JCheckBox cb1 = new JCheckBox("Hindi");
        cb1.setBounds(160, 180, 150, 30);

        JCheckBox cb2 = new JCheckBox("English");
        cb2.setBounds(160, 210, 150, 30);

        JCheckBox cb3 = new JCheckBox("Kiswahili");
        cb3.setBounds(160, 240, 150, 30);

        cb1.setBackground(panel.getBackground());
        cb2.setBackground(panel.getBackground());
        cb3.setBackground(panel.getBackground());

        panel.add(cb1);
        panel.add(cb2);
        panel.add(cb3);

        // ===== BUTTONS =====
        JButton btnOk = new JButton("OK");
        customizeButton(btnOk, 160, 290, buttonFont, new Color(76, 175, 80));

        JButton btnSubmit = new JButton("Submit");
        customizeButton(btnSubmit, 160, 350, buttonFont, new Color(33, 150, 243));

        JButton btnCancel = new JButton("Cancel");
        customizeButton(btnCancel, 160, 410, buttonFont, new Color(244, 67, 54));

        panel.add(btnOk);
        panel.add(btnSubmit);
        panel.add(btnCancel);

        frame.add(panel);
        frame.setVisible(true);
    }

    private static void customizeButton(JButton button, int x, int y, Font font, Color bg) {
        button.setBounds(x, y, 160, 40);
        button.setFont(font);
        button.setBackground(bg);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder());
    }
}
