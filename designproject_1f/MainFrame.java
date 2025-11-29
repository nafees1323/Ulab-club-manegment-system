package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.CardLayout;
import java.util.HashMap;
import java.util.Map;

public class MainFrame extends JFrame {

    // Page keys (NO MainMenu)
    public static final String LOGIN = "LoginPage";
    public static final String REGISTER = "RegisterPage";
    public static final String RESET = "ResetPasswordPage";

    public static final String MEMBER_DASH = "MemberDashboard";
    public static final String MEMBER_VIEW = "MemberViewClubs";
    public static final String MEMBER_EVENTS = "MemberEvents";
    public static final String MEMBER_PROGRESS = "MemberProgress";
    public static final String MEMBER_NOTIFICATION = "MemberNotification";

    public static final String ADMIN_DASH = "AdminDashboard";
    public static final String ADMIN_VIEW_MEMBERS = "AdminViewMembers";
    public static final String ADMIN_APPROVAL = "AdminMemberApproval";
    public static final String ADMIN_EVENTS = "AdminEventManagement";
    public static final String ADMIN_NOTIFICATION = "AdminNotification";
    public static final String ADMIN_DATA = "AdminDataManagement";
    public static final String ADMIN_MEMBER_PROGRESS = "AdminMemberProgress";

    private CardLayout cardLayout;
    private JPanel container;

    // keep pages so we can call refresh()
    private final Map<String, JPanel> pages = new HashMap<>();

    private User currentUser = null;   // Set after login

    public MainFrame() {
        setTitle("ULAB Club Management System");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load dummy data, events, members, points, files
        DataStore.init();

        cardLayout = new CardLayout();
        container = new JPanel(cardLayout);

        // AUTH PAGES
        addPage(new LoginPage(this), LOGIN);
        addPage(new RegisterPage(this), REGISTER);
        addPage(new ResetPasswordPage(this), RESET);

        // MEMBER PAGES
        addPage(new MemberDashboard(this), MEMBER_DASH);
        addPage(new MemberViewClubs(this), MEMBER_VIEW);
        addPage(new MemberEvents(this), MEMBER_EVENTS);
        addPage(new MemberProgress(this), MEMBER_PROGRESS);
        addPage(new MemberNotification(this), MEMBER_NOTIFICATION);

        // ADMIN PAGES
        addPage(new AdminDashboard(this), ADMIN_DASH);
        addPage(new AdminViewMembers(this), ADMIN_VIEW_MEMBERS);
        addPage(new AdminMemberApproval(this), ADMIN_APPROVAL);
        addPage(new AdminEventManagement(this), ADMIN_EVENTS);
        addPage(new AdminNotification(this), ADMIN_NOTIFICATION);
        addPage(new AdminDataManagement(this), ADMIN_DATA);
        addPage(new AdminMemberProgress(this), ADMIN_MEMBER_PROGRESS);

        add(container);

        // Show login page first
        showPage(LOGIN);
    }

    private void addPage(JPanel panel, String key) {
        container.add(panel, key);
        pages.put(key, panel);
    }

    /** Switch page safely */
    public void showPage(String page) {
        try {
            cardLayout.show(container, page);
            // call refresh if the page supports it
            JPanel panel = pages.get(page);
            if (panel instanceof Refreshable) {
                ((Refreshable) panel).refresh();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Page not found: " + page,
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Save logged-in user */
    public void setCurrentUser(User u) {
        this.currentUser = u;
    }

    public User getCurrentUser() {
        return this.currentUser;
    }
}



