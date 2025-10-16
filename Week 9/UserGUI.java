package com.typetutor;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class UserGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("User Registration");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        frame.add(panel);
        placeComponents(panel);

        frame.setVisible(true);
    }

    private static void placeComponents(JPanel panel) {
        panel.setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(10, 10, 80, 25);
        panel.add(userLabel);

        JTextField userText = new JTextField(20);
        userText.setBounds(100, 10, 160, 25);
        panel.add(userText);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(10, 40, 80, 25);
        panel.add(passwordLabel);

        JPasswordField passwordText = new JPasswordField(20);
        passwordText.setBounds(100, 40, 160, 25);
        panel.add(passwordText);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(10, 70, 80, 25);
        panel.add(emailLabel);

        JTextField emailText = new JTextField(20);
        emailText.setBounds(100, 70, 160, 25);
        panel.add(emailText);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(100, 100, 100, 25);
        panel.add(registerButton);

        JLabel messageLabel = new JLabel("");
        messageLabel.setBounds(10, 130, 300, 25);
        panel.add(messageLabel);

        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                String password = new String(passwordText.getPassword());
                String email = emailText.getText();

                // Database connection code
                String url = "jdbc:mysql://localhost:3306/lost_and_found";
                String dbuser = "root";
                String dbpassword = "Vasanth@2006";

                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection conn = DriverManager.getConnection(url, dbuser, dbpassword);
                    String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, username);
                    ps.setString(2, password);
                    ps.setString(3, email);
                    int result = ps.executeUpdate();

                    if (result > 0) {
                        messageLabel.setText("User registered successfully!");
                    }
                    conn.close();
                } catch (Exception ex) {
                    messageLabel.setText("Error: " + ex.getMessage());
                }
            }
        });
    }
}