package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MemberEvents extends JPanel {
    private JList<String> eventList;
    private DefaultListModel<String> model;
    private JCheckBox showJoinedOnly;

    public MemberEvents(MainFrame frame) {
        setLayout(null);

        JLabel title = new JLabel("Upcoming Events");
        title.setBounds(360, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title);

        model = new DefaultListModel<>();
        eventList = new JList<>(model);
        JScrollPane sp = new JScrollPane(eventList);
        sp.setBounds(140, 90, 620, 350);
        add(sp);

        JButton register = new JButton("Register");
        register.setBounds(200, 460, 120, 30);
        add(register);

        JButton unregister = new JButton("Unregister");
        unregister.setBounds(360, 460, 120, 30);
        add(unregister);

        JButton refresh = new JButton("Refresh");
        refresh.setBounds(520, 460, 120, 30);
        add(refresh);

        // Checkbox to show only joined events
        showJoinedOnly = new JCheckBox("Show joined only");
        showJoinedOnly.setBounds(140, 60, 160, 25);
        add(showJoinedOnly);

        JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30);
        add(back);

        back.addActionListener(e -> frame.showPage(MainFrame.MEMBER_DASH));
        refresh.addActionListener(e -> loadEvents(frame.getCurrentUser()));
        showJoinedOnly.addActionListener(e -> loadEvents(frame.getCurrentUser()));

        register.addActionListener(e -> {
            User u = frame.getCurrentUser();
            if (u == null) {
                JOptionPane.showMessageDialog(this, "Login first");
                frame.showPage(MainFrame.LOGIN);
                return;
            }

            int idx = eventList.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(this, "Select an event");
                return;
            }

            List<Event> events = DataStore.listEvents();
            Event ev = events.get(idx);

            boolean ok = DataStore.registerForEvent(u.getUsername(), ev.getId());
            JOptionPane.showMessageDialog(this, ok ? "Registered for event" : "Already registered or error");

            loadEvents(u);
        });

        unregister.addActionListener(e -> {
            User u = frame.getCurrentUser();
            if (u == null) {
                JOptionPane.showMessageDialog(this, "Login first");
                frame.showPage(MainFrame.LOGIN);
                return;
            }

            int idx = eventList.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(this, "Select an event");
                return;
            }

            List<Event> events = DataStore.listEvents();
            Event ev = events.get(idx);

            boolean ok = DataStore.unregisterForEvent(u.getUsername(), ev.getId());
            JOptionPane.showMessageDialog(this, ok ? "Unregistered" : "Error");

            loadEvents(u);
        });

        loadEvents(frame.getCurrentUser());
    }

    private void loadEvents(User u) {
        model.clear();

        List<Event> allEvents = DataStore.listEvents();
        List<String> registered = (u == null) ? List.of() :
                DataStore.listRegisteredEvents(u.getUsername());

        for (Event e : allEvents) {
            boolean isRegistered = registered.contains(e.getId());
            String label = e.getTitle() + " — " + e.getDate() + (isRegistered ? " (Registered)" : "");

            if (showJoinedOnly.isSelected()) {
                if (isRegistered)
                    model.addElement(label);
            } else {
                model.addElement(label);
            }
        }
    }
}

