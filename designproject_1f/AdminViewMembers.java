package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class AdminViewMembers extends JPanel {
    private DefaultListModel<String> model;
    private JList<String> userList;

    public AdminViewMembers(MainFrame frame) {
        setLayout(null);

        JLabel title = new JLabel("View Members");
        title.setBounds(360, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title);

        model = new DefaultListModel<>();
        userList = new JList<>(model);
        JScrollPane sp = new JScrollPane(userList);
        sp.setBounds(120, 80, 660, 420);
        add(sp);

        JButton refresh = new JButton("Refresh");
        refresh.setBounds(300, 520, 100, 30);
        add(refresh);

        JButton deleteBtn = new JButton("Delete User");
        deleteBtn.setBounds(420, 520, 120, 30);
        add(deleteBtn);

        JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30);
        add(back);

        back.addActionListener(e -> frame.showPage(MainFrame.ADMIN_DASH));
        refresh.addActionListener(e -> loadUsers());

        deleteBtn.addActionListener(e -> {
            String selected = userList.getSelectedValue();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Select a user first!");
                return;
            }

            String username = selected.split(" ")[0];
            if (username.equals("admin")) {
                JOptionPane.showMessageDialog(this, "You cannot delete the admin user!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete user: " + username + "?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (DataStore.deleteUser(username)) {
                    JOptionPane.showMessageDialog(this, "User deleted successfully.");
                    loadUsers();
                } else {
                    JOptionPane.showMessageDialog(this, "Error deleting user.");
                }
            }
        });

        loadUsers();
    }

    private void loadUsers() {
        model.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(
                System.getProperty("user.home") + File.separator + "designproject_data" + File.separator + "users.csv"))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                model.addElement(p[0] + " (" + (p.length>3?p[3]:"MEMBER") + ")");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


