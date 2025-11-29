package com.mycompany.designproject_1f;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminEventManagement extends JPanel {
    private DefaultListModel<String> model;
    private JTextField idField, titleField, dateField, statusField;

    public AdminEventManagement(MainFrame frame) {
        setLayout(null);
        JLabel title = new JLabel("Event Management");
        title.setBounds(320, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22)); add(title);

        JLabel idLbl = new JLabel("ID:");
        idLbl.setBounds(80, 70, 60, 25); add(idLbl);
        idField = new JTextField(); idField.setBounds(140, 70, 120, 25); add(idField);

        JLabel tLbl = new JLabel("Title:");
        tLbl.setBounds(280, 70, 60, 25); add(tLbl);
        titleField = new JTextField(); titleField.setBounds(340, 70, 220, 25); add(titleField);

        JLabel dLbl = new JLabel("Date:");
        dLbl.setBounds(580, 70, 60, 25); add(dLbl);
        dateField = new JTextField(); dateField.setBounds(630, 70, 150, 25); add(dateField);

        JLabel sLbl = new JLabel("Status:");
        sLbl.setBounds(80, 110, 60, 25); add(sLbl);
        statusField = new JTextField(); statusField.setBounds(140, 110, 120, 25); add(statusField);

        JButton addBtn = new JButton("Add Event");
        addBtn.setBounds(280, 110, 120, 30); add(addBtn);
        JButton editBtn = new JButton("Edit Event");
        editBtn.setBounds(420, 110, 120, 30); add(editBtn);
        JButton deleteBtn = new JButton("Delete Event");
        deleteBtn.setBounds(560, 110, 120, 30); add(deleteBtn);
        /**JButton listBtn = new JButton("List Events");
        listBtn.setBounds(700, 110, 120, 30); add(listBtn);
**/
        model = new DefaultListModel<>();
        JList<String> eventList = new JList<>(model);
        JScrollPane sp = new JScrollPane(eventList);
        sp.setBounds(80, 160, 740, 360); add(sp);

        JButton back = new JButton("Back");
        back.setBounds(20, 20, 80, 30); add(back);
        back.addActionListener(e -> frame.showPage(MainFrame.ADMIN_DASH));

        addBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            String t = titleField.getText().trim();
            String d = dateField.getText().trim();
            String s = statusField.getText().trim();
            if (id.isEmpty() || t.isEmpty()) { JOptionPane.showMessageDialog(this, "Provide id and title"); return; }
            boolean ok = DataStore.saveEvent(id, t, d, s.isEmpty() ? "Open" : s);
            JOptionPane.showMessageDialog(this, ok ? "Saved" : "Error");
            if (ok) loadEvents();
        });

        editBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            if (id.isEmpty()) { JOptionPane.showMessageDialog(this, "Enter event ID to edit"); return; }
            String t = titleField.getText().trim();
            String d = dateField.getText().trim();
            String s = statusField.getText().trim();
            boolean ok = DataStore.editEvent(id, t.isEmpty() ? "Untitled" : t, d, s.isEmpty() ? "Open" : s);
            JOptionPane.showMessageDialog(this, ok ? "Edited (old row removed, new appended)" : "Error editing");
            if (ok) loadEvents();
        });

        deleteBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            if (id.isEmpty()) { JOptionPane.showMessageDialog(this, "Enter event ID to delete"); return; }
            int confirm = JOptionPane.showConfirmDialog(this, "Delete event " + id + " ? This will also remove registrations for the event.", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;
            boolean ok = DataStore.deleteEvent(id);
            JOptionPane.showMessageDialog(this, ok ? "Deleted" : "Error deleting");
            if (ok) loadEvents();
        });

        //listBtn.addActionListener(e -> loadEvents());
        loadEvents();
    }

    private void loadEvents() {
        model.clear();
        List<Event> events = DataStore.listEvents();
        for (Event ev : events) model.addElement(ev.getId() + " | " + ev.getTitle() + " — " + ev.getDate() + " (" + ev.getStatus() + ")");
        if (events.isEmpty()) model.addElement("No events found.");
    }
}





