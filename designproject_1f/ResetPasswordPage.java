package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;

public class ResetPasswordPage extends JPanel {
    public ResetPasswordPage(MainFrame frame) {
        setLayout(null);

        JLabel title = new JLabel("Reset Password");
        title.setBounds(340, 40, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(280, 140, 100, 25);
        add(userLbl);
        JTextField userField = new JTextField();
        userField.setBounds(380, 140, 200, 25);
        add(userField);

        JLabel newLbl = new JLabel("New Password:");
        newLbl.setBounds(280, 180, 100, 25);
        add(newLbl);
        JPasswordField newField = new JPasswordField();
        newField.setBounds(380, 180, 200, 25);
        add(newField);

        JButton submit = new JButton("Submit");
        submit.setBounds(380, 220, 120, 30);
        add(submit);

        JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30);
        add(back);
        back.addActionListener(e -> {
    User u = frame.getCurrentUser();
    if (u != null) {
        if (u.isAdmin()) frame.showPage(MainFrame.ADMIN_DASH);
        else frame.showPage(MainFrame.MEMBER_DASH);
    } else {
        frame.showPage(MainFrame.LOGIN);
    }
});

        submit.addActionListener(e -> {
            String u = userField.getText().trim();
            String np = new String(newField.getPassword());
            if (u.isEmpty() || np.isEmpty()) { JOptionPane.showMessageDialog(this, "Fill fields"); return; }
            if (DataStore.findUser(u).isEmpty()) { JOptionPane.showMessageDialog(this, "User not found"); return; }
            DataStore.resetPassword(u, np);
            JOptionPane.showMessageDialog(this, "Password updated");
            frame.showPage(MainFrame.LOGIN);
        });
    }
}
