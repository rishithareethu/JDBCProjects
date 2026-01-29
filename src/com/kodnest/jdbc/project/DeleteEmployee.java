package com.kodnest.jdbc.project;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteEmployee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtId;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                DeleteEmployee frame = new DeleteEmployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public DeleteEmployee() {
        setTitle("Delete Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(128, 0, 128));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Delete Employee");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(150, 15, 200, 30);
        contentPane.add(lblTitle);

        JLabel lblId = new JLabel("Enter ID:");
        lblId.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblId.setForeground(Color.YELLOW);
        lblId.setBounds(40, 70, 100, 25);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(160, 70, 120, 30);
        contentPane.add(txtId);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnDelete.setBackground(Color.RED);
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setBounds(80, 130, 120, 35);
        contentPane.add(btnDelete);

        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnBack.setBounds(300, 200, 100, 30);
        contentPane.add(btnBack);

        // 🔴 DELETE BUTTON ACTION
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int confirm = JOptionPane.showConfirmDialog(
                        null,
                        "Are you sure you want to delete this employee?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }

                try {
                    int id = Integer.parseInt(txtId.getText());

                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/company",
                            "root",
                            "Rishitha@123"
                    );

                    PreparedStatement ps = con.prepareStatement(
                            "DELETE FROM employeer WHERE id = ?"
                    );
                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(
                                null,
                                "Employee deleted successfully!",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                        txtId.setText("");
                    } else {
                        JOptionPane.showMessageDialog(
                                null,
                                "Employee ID not found!",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }

                    ps.close();
                    con.close();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter a valid numeric ID",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage(),
                            "Database Error",
                            JOptionPane.ERROR_MESSAGE
                    );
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
