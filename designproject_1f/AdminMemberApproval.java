package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminMemberApproval extends JPanel {
    private DefaultListModel<String> model;
    private JList<String> reqList;

    public AdminMemberApproval(MainFrame frame) {
        setLayout(null);
        JLabel title = new JLabel("Member Approval");
        title.setBounds(300, 20, 400, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22)); add(title);

        model = new DefaultListModel<>();
        reqList = new JList<>(model);
        JScrollPane sp = new JScrollPane(reqList);
        sp.setBounds(120, 80, 660, 360); add(sp);

        JButton approve = new JButton("Approve");
        approve.setBounds(220, 460, 120, 30); add(approve);
        JButton deny = new JButton("Deny");
        deny.setBounds(380, 460, 120, 30); add(deny);
        JButton refresh = new JButton("Refresh");
        refresh.setBounds(540, 460, 120, 30); add(refresh);

        JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30); add(back);
        back.addActionListener(e -> frame.showPage(MainFrame.ADMIN_DASH));

        refresh.addActionListener(e -> loadRequests());

        approve.addActionListener(e -> {
            int idx = reqList.getSelectedIndex();
            if (idx < 0) { JOptionPane.showMessageDialog(this, "Select a request"); return; }
            List<String[]> rows = DataStore.listJoinRequests();
            String[] r = rows.get(idx);
            String username = r.length>0?r[0]:"";
            String clubId = r.length>1?r[1]:"";
            boolean ok = DataStore.approveJoinRequest(username, clubId);
            JOptionPane.showMessageDialog(this, ok ? "Approved and added to club" : "Error approving");
            loadRequests();
        });

        deny.addActionListener(e -> {
            int idx = reqList.getSelectedIndex();
            if (idx < 0) { JOptionPane.showMessageDialog(this, "Select a request"); return; }
            List<String[]> rows = DataStore.listJoinRequests();
            String[] r = rows.get(idx);
            String username = r.length>0?r[0]:"";
            String clubId = r.length>1?r[1]:"";
            boolean ok = DataStore.denyJoinRequest(username, clubId);
            JOptionPane.showMessageDialog(this, ok ? "Denied and removed request" : "Error denying");
            loadRequests();
        });

        // initial load
        loadRequests();
    }

    private void loadRequests() {
        model.clear();
        List<String[]> rows = DataStore.listJoinRequests();
        for (String[] r : rows) {
            String username = r.length>0?r[0]:"?";
            String clubId = r.length>1?r[1]:"?";
            String ts = r.length>2?r[2]:"";
            String clubName = clubId;
            for (Club c : DataStore.listClubs()) if (c.getId().equals(clubId)) clubName = c.getName();
            String label ="Member "+ username + " → " + clubName + " (requested)";
            model.addElement(label);
        }
        if (rows.isEmpty()) model.addElement("No pending join requests.");
    }
}



