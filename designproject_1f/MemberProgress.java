package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MemberProgress extends JPanel implements Refreshable {
    private final MainFrame frame;
    private final JTextArea area;
    private final JLabel pointLabel;

    public MemberProgress(MainFrame frame) {
        this.frame = frame;
        setLayout(null);

        JLabel title = new JLabel("Member Progress");
        title.setBounds(340, 30, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title);

        pointLabel = new JLabel(); // will use HTML to allow bold
        pointLabel.setBounds(120, 70, 400, 30);
        pointLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(pointLabel);

        area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(120, 110, 660, 450);
        add(sp);

        JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30);
        add(back);
        back.addActionListener(e -> frame.showPage(MainFrame.MEMBER_DASH));

        // initial populate
        refresh();
    }

    @Override
    public void refresh() {
        User u = frame.getCurrentUser();
        StringBuilder sb = new StringBuilder();

        if (u == null) {
            pointLabel.setText("<html><b>Please login to see progress.</b></html>");
            area.setText("");
            return;
        }

        // fetch points and registrations fresh from DataStore
        Integer points = DataStore.getMemberPoints(u.getUsername());
        if (points == null) points = 0;
        List<String> regs = DataStore.listRegistrations(u.getUsername());

        // bold the point text using HTML in JLabel
        pointLabel.setText("<html><b>My Point is: " + points + "</b></html>");

       
        sb.append("Events perticipated: ").append(regs.size()).append("\n");
        for (String id : regs) {
    Event e = DataStore.getEventById(id);
    if (e != null) {
        sb.append("- Event: ").append(e.getTitle()).append("\n");
    } else {
        sb.append("- Event ID: ").append(id).append(" (not found)\n");
    }
}


        area.setText(sb.toString());
    }
}


