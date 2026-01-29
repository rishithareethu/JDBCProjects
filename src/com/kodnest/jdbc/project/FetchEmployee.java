package com.kodnest.jdbc.project;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;

public class FetchEmployee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtId;
    private JTextArea txtrResult;   // ✅ class-level declaration

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FetchEmployee frame = new FetchEmployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FetchEmployee() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(255, 0, 0));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("FETCH EMPLOYEE");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setBounds(113, 10, 183, 19);
        contentPane.add(lblTitle);

        JLabel lblId = new JLabel("Enter Id:");
        lblId.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblId.setBounds(52, 72, 80, 28);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(153, 72, 116, 35);
        contentPane.add(txtId);

        JButton btnFetch = new JButton("FETCH");
        btnFetch.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnFetch.setBounds(79, 117, 108, 33);
        contentPane.add(btnFetch);

        // ✅ JTextArea initialized properly
        txtrResult = new JTextArea();
        txtrResult.setEditable(false);
        txtrResult.setBounds(37, 160, 355, 69);
        contentPane.add(txtrResult);

        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnBack.setBounds(331, 239, 84, 20);
        contentPane.add(btnBack);

        // ✅ SINGLE ActionListener with JDBC code
        btnFetch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                Connection con = null;
                PreparedStatement ps = null;
                ResultSet rs = null;

                String driver = "com.mysql.cj.jdbc.Driver";
                String url = "jdbc:mysql://localhost:3306/company";
                String user = "root";
                String password = "Rishitha@123";
                String sql = "select * from employeer where id = ?";

                try {
                    int id = Integer.parseInt(txtId.getText());

                    Class.forName(driver);
                    con = DriverManager.getConnection(url, user, password);

                    ps = con.prepareStatement(sql);
                    ps.setInt(1, id);
                    rs = ps.executeQuery();

                    if (rs.next()) {
                        txtrResult.setText(
                                "ID : " + rs.getInt(1) + "\n" +
                                "Name : " + rs.getString(2) + "\n" +
                                "Gender : " + rs.getString(3) + "\n" +
                                "Salary : " + rs.getInt(4)
                        );
                    } else {
                        JOptionPane.showMessageDialog(null, "No employee found");
                        txtrResult.setText("");
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Enter valid numeric ID");
                } catch (Exception ex) {
                    ex.printStackTrace();
                } finally {
                    try {
                        if (rs != null) rs.close();
                        if (ps != null) ps.close();
                        if (con != null) con.close();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });

        btnBack.addActionListener(e -> {
            new indexPage().setVisible(true);
            dispose();
        });
    }
}
