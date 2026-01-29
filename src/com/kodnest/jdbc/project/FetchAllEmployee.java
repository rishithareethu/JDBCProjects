package com.kodnest.jdbc.project;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Font;
import java.sql.*;

public class FetchAllEmployee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable table;
    private DefaultTableModel model;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FetchAllEmployee frame = new FetchAllEmployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FetchAllEmployee() {
        setTitle("Fetch All Employees");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 550, 350);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(128, 0, 64));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblNewLabel = new JLabel("FETCH ALL EMPLOYEES");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel.setForeground(Color.WHITE);
        lblNewLabel.setBounds(160, 10, 220, 30);
        contentPane.add(lblNewLabel);

        // ✅ Table Model
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[] {
            "ID", "Name", "Gender", "Salary"
        });

        // ✅ JTable
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 60, 480, 170);
        contentPane.add(scrollPane);

        // ✅ FETCH ALL BUTTON
        JButton btnFetchAll = new JButton("FETCH ALL");
        btnFetchAll.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnFetchAll.setBounds(30, 250, 130, 30);
        contentPane.add(btnFetchAll);

        // ✅ BACK BUTTON
        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnBack.setBounds(380, 250, 130, 30);
        contentPane.add(btnBack);

        // 🔵 FETCH ALL ACTION
        btnFetchAll.addActionListener(e -> fetchAllEmployees());

        // 🔵 BACK ACTION
        btnBack.addActionListener(e -> {
            new indexPage().setVisible(true);
            dispose();
        });
    }

    // ✅ JDBC FETCH ALL METHOD
    private void fetchAllEmployees() {

        model.setRowCount(0); // clear old data

        String url = "jdbc:mysql://localhost:3306/company";
        String user = "root";
        String password = "Rishitha@123";
        String sql = "SELECT * FROM employeer";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getInt(4)
                });
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
