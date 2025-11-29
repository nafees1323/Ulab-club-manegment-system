package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class AdminMemberProgress extends JPanel {
    private final DefaultListModel<String> model;

    public AdminMemberProgress(MainFrame frame) {
        setLayout(null);
        JLabel title = new JLabel("Members Progress (Points)");
        title.setBounds(300, 20, 400, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22)); add(title);

        model = new DefaultListModel<>();
        JList<String> list = new JList<>(model);
        JScrollPane sp = new JScrollPane(list);
        sp.setBounds(120, 80, 660, 420); add(sp);

        JButton refresh = new JButton("Refresh");
        refresh.setBounds(320, 520, 120, 30); add(refresh);
        JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30); add(back);
        back.addActionListener(e -> frame.showPage(MainFrame.ADMIN_DASH));
        refresh.addActionListener(e -> loadProgress());

        loadProgress();
    }

    private void loadProgress() {
        model.clear();
        Map<String,Integer> points = DataStore.listMemberPoints();
        if (points.isEmpty()) model.addElement("No points data yet.");
        else {
            for (Map.Entry<String,Integer> en : points.entrySet()) {
                model.addElement(en.getKey() + " → " + en.getValue() + " pts");
            }
        }
    }
}

