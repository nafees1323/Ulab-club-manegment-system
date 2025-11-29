package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MemberViewClubs extends JPanel {
    private JList<String> clubList;
    private DefaultListModel<String> listModel;
    private JCheckBox showJoinedOnly;

    public MemberViewClubs(MainFrame frame) {
        setLayout(null);

        // Title
        JLabel title = new JLabel("View Clubs");
        title.setBounds(360, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title);

        // Club list
        listModel = new DefaultListModel<>();
        clubList = new JList<>(listModel);
        JScrollPane sp = new JScrollPane(clubList);
        sp.setBounds(140, 90, 620, 350);
        add(sp);

        // Buttons
        JButton join = new JButton("Join");
        join.setBounds(200, 460, 120, 30);
        add(join);

        JButton leave = new JButton("Leave");
        leave.setBounds(360, 460, 120, 30);
        add(leave);

        JButton refresh = new JButton("Refresh");
        refresh.setBounds(520, 460, 120, 30);
        add(refresh);

        // Show joined only checkbox
        showJoinedOnly = new JCheckBox("Show joined only");
        showJoinedOnly.setBounds(140, 60, 160, 25);
        add(showJoinedOnly);

        // Back button
        JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30);
        add(back);
        back.addActionListener(e -> frame.showPage(MainFrame.MEMBER_DASH));

        // Refresh & checkbox actions
        refresh.addActionListener(e -> loadClubs(frame.getCurrentUser()));
        showJoinedOnly.addActionListener(e -> loadClubs(frame.getCurrentUser()));

        // Join club action (fixed for all clubs)
        join.addActionListener(e -> {
            User u = frame.getCurrentUser();
            if (u == null) { 
                JOptionPane.showMessageDialog(this, "Login first"); 
                frame.showPage(MainFrame.LOGIN); 
                return; 
            }
            int idx = clubList.getSelectedIndex();
            if (idx < 0) { 
                JOptionPane.showMessageDialog(this, "Select a club"); 
                return; 
            }
            List<Club> clubs = DataStore.listClubs();
            Club c = clubs.get(idx);

            boolean ok = DataStore.requestJoinClub(u.getUsername(), c.getId());
            if (ok) {
                JOptionPane.showMessageDialog(this, "Join request submitted. Wait for admin approval.");
            } else {
                JOptionPane.showMessageDialog(this, "Already a member or request exists.");
            }
            loadClubs(frame.getCurrentUser());
        });

        // Leave club action
        leave.addActionListener(e -> {
            User u = frame.getCurrentUser();
            if (u == null) { 
                JOptionPane.showMessageDialog(this, "Login first"); 
                frame.showPage(MainFrame.LOGIN); 
                return; 
            }
            int idx = clubList.getSelectedIndex();
            if (idx < 0) { 
                JOptionPane.showMessageDialog(this, "Select a club"); 
                return; 
            }
            List<Club> clubs = DataStore.listClubs();
            Club c = clubs.get(idx);
            boolean ok = DataStore.leaveClub(u.getUsername(), c.getId());
            JOptionPane.showMessageDialog(this, ok ? "Left club" : "Error");
            loadClubs(frame.getCurrentUser());
        });

        // Initial load
        loadClubs(frame.getCurrentUser());
    }

    private void loadClubs(User currentUser) {
        listModel.clear();
        List<Club> clubs = DataStore.listClubs();
        List<String> joined = currentUser == null ? List.of() : DataStore.listMemberships(currentUser.getUsername());

        for (Club c : clubs) {
            boolean isJoined = joined.contains(c.getId());
            String label = c.getName() + " - " + c.getDescription() + (isJoined ? " (Joined)" : "");
            if (showJoinedOnly.isSelected()) {
                if (isJoined) listModel.addElement(label);
            } else {
                listModel.addElement(label);
            }
        }

        if (clubs.isEmpty()) listModel.addElement("No clubs available.");
    }
}





