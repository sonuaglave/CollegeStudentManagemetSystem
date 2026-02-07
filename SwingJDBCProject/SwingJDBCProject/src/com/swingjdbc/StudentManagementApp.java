package com.swingjdbc;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentManagementApp {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Management System");
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        // ====== TOP PANEL ======
        JPanel top = new JPanel(new GridLayout(4, 2, 5, 5));

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField courseField = new JTextField();

        JButton addBtn = new JButton("Add Student");
        JButton deleteBtn = new JButton("Delete Selected");

        top.add(new JLabel("Name:"));
        top.add(nameField);
        top.add(new JLabel("Email:"));
        top.add(emailField);
        top.add(new JLabel("Course:"));
        top.add(courseField);
        top.add(addBtn);
        top.add(deleteBtn);

        frame.add(top, BorderLayout.NORTH);

        // ====== TABLE ======
        DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Name", "Email", "Course"}, 0);
        JTable table = new JTable(model);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);

        // ====== LOAD DATA ======
        Runnable loadData = () -> {
            model.setRowCount(0);
            ArrayList<Student> students = StudentDAO.getAllStudents();
            for (Student s : students) {
                model.addRow(new Object[]{
                    s.getId(), s.getName(), s.getEmail(), s.getCourse()
                });
            }
        };
        loadData.run();

        // ====== ADD BUTTON ======
        addBtn.addActionListener(e -> {
            StudentDAO.addStudent(
                nameField.getText(),
                emailField.getText(),
                courseField.getText()
            );
            nameField.setText("");
            emailField.setText("");
            courseField.setText("");
            loadData.run();
            JOptionPane.showMessageDialog(frame, "Student Added Successfully");
        });

        // ====== DELETE BUTTON ======
        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int id = (int) model.getValueAt(row, 0);
                StudentDAO.deleteStudent(id);
                loadData.run();
            } else {
                JOptionPane.showMessageDialog(frame, "Select a row first");
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
