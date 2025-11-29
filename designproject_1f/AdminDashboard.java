package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JPanel {
    public AdminDashboard(MainFrame frame) {
        setLayout(null);
        
//For admin dashboard full page swing
        JLabel title = new JLabel("Admin Dashboard");
        title.setBounds(320, 30, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title);
//Buttons
        JButton viewMembers = new JButton("View Members");
        viewMembers.setBounds(120, 100, 180, 40);
        add(viewMembers);

        JButton approval = new JButton("Member Approval");
        approval.setBounds(340, 100, 180, 40);
        add(approval);

        JButton events = new JButton("Event Management");
        events.setBounds(560, 100, 180, 40);
        add(events);

        JButton notification = new JButton("Notifications");
        notification.setBounds(120, 160, 180, 40);
        add(notification);

        JButton viewProgress = new JButton("Members Progress");
        viewProgress.setBounds(340, 160, 180, 40);
        add(viewProgress);

        JButton dataManager = new JButton("Admin Data Manager");
        dataManager.setBounds(560, 160, 180, 40);
        add(dataManager);

        JButton logout = new JButton("Logout");
        logout.setBounds(20, 20, 100, 30);
        add(logout);

        // Action listeners
        logout.addActionListener(e -> {
            frame.setCurrentUser(null);
            frame.showPage(MainFrame.LOGIN);
        });

        viewMembers.addActionListener(e -> frame.showPage(MainFrame.ADMIN_VIEW_MEMBERS));
        approval.addActionListener(e -> frame.showPage(MainFrame.ADMIN_APPROVAL));
        events.addActionListener(e -> {
            frame.showPage(MainFrame.ADMIN_EVENTS);
            // ensure event page refresh (if it has a refresh method, you could call it)
        });
        notification.addActionListener(e -> frame.showPage(MainFrame.ADMIN_NOTIFICATION));
        viewProgress.addActionListener(e -> frame.showPage(MainFrame.ADMIN_MEMBER_PROGRESS));
        dataManager.addActionListener(e -> frame.showPage(MainFrame.ADMIN_DATA));
    }
}



