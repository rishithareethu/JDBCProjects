package com.kodnest.jdbc.project;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class ADDEMPLOYEE extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtGender;
    private JTextField txtSalary;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                ADDEMPLOYEE frame = new ADDEMPLOYEE();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public ADDEMPLOYEE() {
        setTitle("Add Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBackground(Color.RED);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("ADD EMPLOYEE");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitle.setBounds(150, 20, 200, 25);
        contentPane.add(lblTitle);

        JLabel lblId = new JLabel("Enter ID");
        lblId.setBounds(40, 70, 100, 20);
        contentPane.add(lblId);

        JLabel lblName = new JLabel("Enter Name");
        lblName.setBounds(40, 100, 100, 20);
        contentPane.add(lblName);

        JLabel lblGender = new JLabel("Enter Gender");
        lblGender.setBounds(40, 130, 100, 20);
        contentPane.add(lblGender);

        JLabel lblSalary = new JLabel("Enter Salary");
        lblSalary.setBounds(40, 160, 100, 20);
        contentPane.add(lblSalary);

        txtId = new JTextField();
        txtId.setBounds(160, 70, 200, 20);
        contentPane.add(txtId);

        txtName = new JTextField();
        txtName.setBounds(160, 100, 200, 20);
        contentPane.add(txtName);

        txtGender = new JTextField();
        txtGender.setBounds(160, 130, 200, 20);
        contentPane.add(txtGender);

        txtSalary = new JTextField();
        txtSalary.setBounds(160, 160, 200, 20);
        contentPane.add(txtSalary);

        JButton btnAdd = new JButton("Add Employee");
        btnAdd.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnAdd.setBounds(140, 200, 160, 30);
        contentPane.add(btnAdd);

        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnBack.setBounds(320, 230, 90, 25);
        contentPane.add(btnBack);

        // 🔵 ADD EMPLOYEE BUTTON ACTION
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try {
                    int id = Integer.parseInt(txtId.getText());
                    String name = txtName.getText();
                    String gender = txtGender.getText();
                    int salary = Integer.parseInt(txtSalary.getText());

                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/company",
                            "root",
                            "Rishitha@123"
                    );

                    PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO employeer VALUES (?,?,?,?)"
                    );

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, gender);
                    ps.setInt(4, salary);

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                                null,
                                "Employee added successfully!",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE
                        );

                        // clear fields
                        txtId.setText("");
                        txtName.setText("");
                        txtGender.setText("");
                        txtSalary.setText("");
                    }

                    ps.close();
                    con.close();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter valid numeric values for ID and Salary"
                    );
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        // 🔵 BACK BUTTON ACTION
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new indexPage().setVisible(true);
                dispose();
            }
        });
    }
}
