package com.kodnest.jdbc.project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;

    public LoginPage() {

        setTitle("Login");
        setSize(350,250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.LIGHT_GRAY);

        JLabel lblTitle = new JLabel("LOGIN");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitle.setBounds(140, 20, 100, 30);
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

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(60, 160, 90, 30);
        add(btnLogin);

        JButton btnSignup = new JButton("Signup");
        btnSignup.setBounds(180, 160, 90, 30);
        add(btnSignup);

        // 🔵 LOGIN ACTION
        btnLogin.addActionListener(e -> login());

        // 🔵 SIGNUP ACTION
        btnSignup.addActionListener(e -> {
            new SignupPage().setVisible(true);
            dispose();
        });
    }

    private void login() {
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
                "SELECT * FROM login WHERE username=? AND password=?"
            );

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful");
                new indexPage().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new LoginPage().setVisible(true);
    }
}
