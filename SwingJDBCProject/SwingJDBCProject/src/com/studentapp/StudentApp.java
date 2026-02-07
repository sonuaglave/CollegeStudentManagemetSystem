package com.studentapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentApp {

    static DefaultTableModel model;

    public static void loadTable() {
        model.setRowCount(0);
        for (Object[] row : StudentDAO.getAllStudents()) {
            model.addRow(row);
        }
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Registration System");
        frame.setSize(700, 450);
        frame.setLayout(new BorderLayout(10, 10));

        // ===== FORM PANEL =====
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextField course = new JTextField();

        form.add(new JLabel("Name"));
        form.add(name);
        form.add(new JLabel("Email"));
        form.add(email);
        form.add(new JLabel("Course"));
        form.add(course);

        // ===== BUTTON PANEL =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addBtn = new JButton("Add");
        JButton delBtn = new JButton("Delete");

        btnPanel.add(addBtn);
        btnPanel.add(delBtn);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(btnPanel, BorderLayout.EAST);

        frame.add(top, BorderLayout.NORTH);

        // ===== TABLE =====
        model = new DefaultTableModel(
            new String[]{"ID", "Name", "Email", "Course"}, 0);
        JTable table = new JTable(model);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);

        loadTable();

        // ===== ADD BUTTON ACTION =====
        addBtn.addActionListener(e -> {
            if (name.getText().isEmpty() || email.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Enter Name and Email");
                return;
            }
            StudentDAO.addStudent(
                name.getText(), email.getText(), course.getText());
            name.setText("");
            email.setText("");
            course.setText("");
            loadTable();
        });

        // ===== DELETE BUTTON ACTION =====
        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int id = (int) model.getValueAt(row, 0);
                StudentDAO.deleteStudent(id);
                loadTable();
            } else {
                JOptionPane.showMessageDialog(frame, "Select a row first");
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
