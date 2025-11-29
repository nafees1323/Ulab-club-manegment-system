package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class AdminDataManagement extends JPanel {

    public AdminDataManagement(MainFrame frame) {
        setLayout(null);

        JLabel title = new JLabel("Club Data");
        title.setBounds(320, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(120, 80, 660, 480);
        add(sp);

        JButton viewUsers = new JButton("View users.csv");
        viewUsers.setBounds(120, 560, 140, 30);
        add(viewUsers);

        /**JButton viewEvents = new JButton("View events.csv");
        viewEvents.setBounds(280, 560, 140, 30);
        add(viewEvents);**/

        JButton viewClubs = new JButton("View clubs.csv");
        viewClubs.setBounds(440, 560, 140, 30);
        add(viewClubs);

        JButton viewMemberships = new JButton("club memberships");
        viewMemberships.setBounds(600, 560, 140, 30);
        add(viewMemberships);

        // NEW BUTTON (your added one)
        JButton viewEventRegistrations = new JButton("Event Registrations");
        viewEventRegistrations.setBounds(280, 560, 140, 30);
        add(viewEventRegistrations);

        JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30);
        add(back);

        // Button actions
        back.addActionListener(e -> frame.showPage(MainFrame.ADMIN_DASH));
        viewUsers.addActionListener(e -> area.setText(readFile("users.csv")));
        //viewEvents.addActionListener(e -> area.setText(readFile("events.csv")));
        viewClubs.addActionListener(e -> area.setText(readFile("clubs.csv")));

        // Show membership data (username -> club name)
        viewMemberships.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append("Member → Club\n-------------------------\n");

            try {
                Path membershipsPath = Paths.get(System.getProperty("user.home"), "designproject_data", "memberships.csv");
                Path clubsPath = Paths.get(System.getProperty("user.home"), "designproject_data", "clubs.csv");

                // Read club ID → club name mapping
                Map<String, String> clubNames = new HashMap<>();
                if (Files.exists(clubsPath)) {
                    for (String line : Files.readAllLines(clubsPath)) {
                        String[] p = line.split(",", 3);
                        if (p.length >= 2) clubNames.put(p[0], p[1]);
                    }
                }

                // Read membership data
                if (Files.exists(membershipsPath)) {
                    for (String line : Files.readAllLines(membershipsPath)) {
                        String[] p = line.split(",", 2);
                        if (p.length >= 2) {
                            String username = p[0];
                            String clubId = p[1];
                            String clubName = clubNames.getOrDefault(clubId, "Unknown Club");
                            sb.append(username).append(" → ").append(clubName).append("\n");
                        }
                    }
                } else {
                    sb.append("No membership data found.");
                }
            } catch (IOException ex) {
                sb.append("Error reading memberships: ").append(ex.getMessage());
            }

            area.setText(sb.toString());
        });


        // ✅ Event Registration Button Action FIXED + INSIDE CONSTRUCTOR
        viewEventRegistrations.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append("Member → Event\n------------------------------\n");

            try {
                Path regPath = Paths.get(System.getProperty("user.home"), "designproject_data", "registrations.csv");
                Path eventsPath = Paths.get(System.getProperty("user.home"), "designproject_data", "events.csv");

                // Load eventId → eventTitle mapping
                Map<String, String> eventNames = new HashMap<>();
                if (Files.exists(eventsPath)) {
                    for (String line : Files.readAllLines(eventsPath)) {
                        String[] p = line.split(",", 4);
                        if (p.length >= 2) eventNames.put(p[0], p[1]);
                    }
                }

                // Read registrations
                if (Files.exists(regPath)) {
                    for (String line : Files.readAllLines(regPath)) {
                        String[] p = line.split(",", 2);
                        if (p.length >= 2) {
                            String username = p[0];
                            String eventId = p[1];
                            String eventName = eventNames.getOrDefault(eventId, "Unknown Event");
                            sb.append(username).append(" → ").append(eventName).append("\n");
                        }
                    }
                } else {
                    sb.append("No event registrations found.");
                }

            } catch (IOException ex) {
                sb.append("Error reading registrations: ").append(ex.getMessage());
            }

            area.setText(sb.toString());
        });
    }

    private String readFile(String name) {
        Path p = Paths.get(System.getProperty("user.home"), "designproject_data", name);
        try {
            return Files.readString(p);
        } catch (IOException e) {
            return "Error reading " + name + ": " + e.getMessage();
        }
    }
}



