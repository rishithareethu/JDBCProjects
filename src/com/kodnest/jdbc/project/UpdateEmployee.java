package com.kodnest.jdbc.project;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class UpdateEmployee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtGender;
    private JTextField txtSalary;

  
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UpdateEmployee frame = new UpdateEmployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    
    public UpdateEmployee() {

        setTitle("Update Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 320);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(255, 128, 128));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Update Employee");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitle.setBounds(140, 15, 200, 25);
        contentPane.add(lblTitle);

        JLabel lblId = new JLabel("Enter ID:");
        lblId.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblId.setForeground(Color.BLUE);
        lblId.setBounds(20, 60, 100, 25);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(140, 60, 120, 25);
        contentPane.add(txtId);

        JLabel lblName = new JLabel("New Name:");
        lblName.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblName.setForeground(Color.WHITE);
        lblName.setBounds(20, 95, 100, 25);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(140, 95, 120, 25);
        contentPane.add(txtName);

        JButton btnUpdateName = new JButton("Update Name");
        btnUpdateName.setBounds(280, 95, 140, 25);
        contentPane.add(btnUpdateName);

        JLabel lblGender = new JLabel("New Gender:");
        lblGender.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblGender.setForeground(Color.WHITE);
        lblGender.setBounds(20, 130, 120, 25);
        contentPane.add(lblGender);

        txtGender = new JTextField();
        txtGender.setBounds(140, 130, 120, 25);
        contentPane.add(txtGender);

        JButton btnUpdateGender = new JButton("Update Gender");
        btnUpdateGender.setBounds(280, 130, 140, 25);
        contentPane.add(btnUpdateGender);

        JLabel lblSalary = new JLabel("New Salary:");
        lblSalary.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblSalary.setForeground(Color.WHITE);
        lblSalary.setBounds(20, 165, 120, 25);
        contentPane.add(lblSalary);

        txtSalary = new JTextField();
        txtSalary.setBounds(140, 165, 120, 25);
        contentPane.add(txtSalary);

        JButton btnUpdateSalary = new JButton("Update Salary");
        btnUpdateSalary.setBounds(280, 165, 140, 25);
        contentPane.add(btnUpdateSalary);

        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnBack.setForeground(Color.BLUE);
        btnBack.setBounds(300, 215, 100, 25);
        contentPane.add(btnBack);

       
        btnUpdateName.addActionListener(e -> updateEmployee(1));
        btnUpdateGender.addActionListener(e -> updateEmployee(2));
        btnUpdateSalary.addActionListener(e -> updateEmployee(3));

        btnBack.addActionListener(e -> {
            indexPage ip = new indexPage();
            ip.setVisible(true);
            this.dispose();
        });
    }

   
    private void updateEmployee(int choice) {

        Connection con = null;
        PreparedStatement ps = null;

        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/company";
        String user = "root";
        String password = "Rishitha@123";

        String sqlName = "UPDATE employeer SET name=? WHERE id=?";
        String sqlGender = "UPDATE employeer SET gender=? WHERE id=?";
        String sqlSalary = "UPDATE employeer SET salary=? WHERE id=?";

        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);

            int id = Integer.parseInt(txtId.getText());

            switch (choice) {
                case 1:
                    ps = con.prepareStatement(sqlName);
                    ps.setString(1, txtName.getText());
                    ps.setInt(2, id);
                    break;

                case 2:
                    ps = con.prepareStatement(sqlGender);
                    ps.setString(1, txtGender.getText());
                    ps.setInt(2, id);
                    break;

                case 3:
                    ps = con.prepareStatement(sqlSalary);
                    ps.setDouble(1, Double.parseDouble(txtSalary.getText()));
                    ps.setInt(2, id);
                    break;
            }

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Employee Updated Successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Employee ID Not Found");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
