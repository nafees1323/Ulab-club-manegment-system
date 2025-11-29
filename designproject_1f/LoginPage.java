package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends JPanel {
    public LoginPage(MainFrame frame) {
        setLayout(null);
        
         JLabel title1 = new JLabel("Welcome to Ulab Club Manegment System");
        title1.setBounds(180, 40, 600, 40);
        title1.setFont(new Font("Arial", Font.BOLD, 24));
        add(title1);

        JLabel title = new JLabel("Login");
        title.setBounds(360, 80, 200, 40);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(260, 140, 100, 25);
        add(userLbl);
        JTextField userField = new JTextField();
        userField.setBounds(360, 140, 220, 25);
        add(userField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(260, 180, 100, 25);
        add(passLbl);
        JPasswordField passField = new JPasswordField();
        passField.setBounds(360, 180, 220, 25);
        add(passField);

        JButton forgetBtn = new JButton("Forget Password");
        forgetBtn.setBounds(360, 230, 100, 30);
        add(forgetBtn);

        // NEW: Register and Forget Password buttons
        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(480, 230, 100, 30);
        add(registerBtn);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(360, 270, 220, 30);
        add(loginBtn);

        /**JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30);
        add(back);

        // Back here should log out / go to login (if you had a welcome page change accordingly)
        back.addActionListener(e -> {
            frame.setCurrentUser(null);
            frame.showPage(MainFrame.LOGIN);
        });**/

        registerBtn.addActionListener(e -> frame.showPage(MainFrame.REGISTER));
        forgetBtn.addActionListener(e -> frame.showPage(MainFrame.RESET));

        loginBtn.addActionListener(e -> {
            String u = userField.getText().trim();
            String p = new String(passField.getPassword());
            if (u.isEmpty() || p.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter username and password");
                return;
            }
            var opt = DataStore.findUser(u);
            if (opt.isEmpty()) { JOptionPane.showMessageDialog(this, "User not found"); return; }
            var user = opt.get();
            if (!user.getPassword().equals(p)) { JOptionPane.showMessageDialog(this, "Wrong password"); return; }
            // login ok
            frame.setCurrentUser(user);
            JOptionPane.showMessageDialog(this, "Welcome " + user.getUsername() + " (" + user.getRole() + ")");
            if (user.isAdmin()) frame.showPage(MainFrame.ADMIN_DASH);
            else frame.showPage(MainFrame.MEMBER_DASH);
        });
    }
}

