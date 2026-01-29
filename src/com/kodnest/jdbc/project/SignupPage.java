package com.kodnest.jdbc.project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SignupPage extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;

    public SignupPage() {

        setTitle("Signup");
        setSize(350,250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.CYAN);

        JLabel lblTitle = new JLabel("SIGNUP");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitle.setBounds(130, 20, 100, 30);
        add(lblTitle);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(40, 70, 100, 25);
        add(lblUser);

        txtUser = new JTextField();
        txtUser.setBounds(140, 70, 150, 25);
        add(txtUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(40, 110, 100, 25);
        add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(140, 110, 150, 25);
        add(txtPass);

        JButton btnSignup = new JButton("Signup");
        btnSignup.setBounds(60, 160, 90, 30);
        add(btnSignup);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(180, 160, 90, 30);
        add(btnBack);

        // 🔵 SIGNUP ACTION
        btnSignup.addActionListener(e -> signup());

        // 🔵 BACK TO LOGIN
        btnBack.addActionListener(e -> {
            new LoginPage().setVisible(true);
            dispose();
        });
    }

    private void signup() {
        try {
            String user = txtUser.getText();
            String pass = new String(txtPass.getPassword());

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company",
                "root",
                "Rishitha@123"
            );

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO login VALUES (?,?)"
            );

            ps.setString(1, user);
            ps.setString(2, pass);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Signup Successful");
            new indexPage().setVisible(true);
            dispose();

            con.close();

        } catch (SQLIntegrityConstraintViolationException ex) {
            JOptionPane.showMessageDialog(this, "Username already exists");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
