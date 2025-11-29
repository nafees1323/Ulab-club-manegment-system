package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;

public class MemberDashboard extends JPanel {
    public MemberDashboard(MainFrame frame) {
        setLayout(null);

        JLabel title = new JLabel("Member Dashboard");
        title.setBounds(300, 30, 400, 40);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title);

        JButton viewClubs = new JButton("View Clubs");
        viewClubs.setBounds(140, 140, 180, 40);
        add(viewClubs);

        JButton events = new JButton("Upcoming Events");
        events.setBounds(360, 140, 180, 40);
        add(events);

        JButton progress = new JButton("Progress");
        progress.setBounds(580, 140, 180, 40);
        add(progress);

        // ✨ NEW Notification Button
        JButton notification = new JButton("Notifications");
        notification.setBounds(360, 200, 180, 40);
        add(notification);

        JButton logout = new JButton("Logout");
        logout.setBounds(20, 20, 100, 30);
        add(logout);

        // Action Listeners
        logout.addActionListener(e -> {
            frame.setCurrentUser(null);
            frame.showPage(MainFrame.LOGIN);
        });

        viewClubs.addActionListener(e -> frame.showPage(MainFrame.MEMBER_VIEW));
        events.addActionListener(e -> frame.showPage(MainFrame.MEMBER_EVENTS));
        progress.addActionListener(e -> frame.showPage(MainFrame.MEMBER_PROGRESS));
        notification.addActionListener(e -> frame.showPage(MainFrame.MEMBER_NOTIFICATION)); // Open mem notification
    }
}


