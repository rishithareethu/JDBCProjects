package com.kodnest.jdbc.project;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class indexPage extends JFrame {

    public indexPage() {

        setTitle("Employee Management System");
        setSize(500,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setBackground(new Color(0,128,0));

        // 🔹 TITLE
        JLabel title = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        title.setFont(new Font("Tahoma", Font.BOLD, 16));
        title.setBounds(43,323,400,0);
        getContentPane().add(title);

        // 🔹 BUTTONS
        JButton btnAdd = new JButton("ADD EMPLOYEE");
        btnAdd.setBounds(40,80,180,40);
        getContentPane().add(btnAdd);

        JButton btnFetch = new JButton("FETCH EMPLOYEE");
        btnFetch.setBounds(260,80,180,40);
        getContentPane().add(btnFetch);

        JButton btnFetchAll = new JButton("FETCH ALL EMPLOYEE");
        btnFetchAll.setBounds(40,140,180,40);
        getContentPane().add(btnFetchAll);

        JButton btnDelete = new JButton("DELETE EMPLOYEE");
        btnDelete.setBounds(260,140,180,40);
        getContentPane().add(btnDelete);

        JButton btnUpdate = new JButton("UPDATE EMPLOYEE");
        btnUpdate.setBounds(150,200,200,40);
        getContentPane().add(btnUpdate);

        JButton btnLogout = new JButton("LOGOUT");
        btnLogout.setBounds(150,260,200,35);
        getContentPane().add(btnLogout);

        // 🔵 NAVIGATION
        btnAdd.addActionListener(e -> openPage(new ADDEMPLOYEE()));
        btnFetch.addActionListener(e -> openPage(new FetchEmployee()));
        btnFetchAll.addActionListener(e -> openPage(new FetchAllEmployee()));
        btnDelete.addActionListener(e -> openPage(new DeleteEmployee()));
        btnUpdate.addActionListener(e -> openPage(new UpdateEmployee()));

        // 🔵 LOGOUT
        btnLogout.addActionListener(e -> {
            new LoginPage().setVisible(true);
            dispose();
        });
    }

    // 🔹 COMMON METHOD TO OPEN NEW PAGE
    private void openPage(JFrame frame) {
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        dispose();
    }
}
