
package com.reservation.gui;

import com.reservation.dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginForm() {

        setTitle("Online Reservation System");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // Heading
        JLabel heading = new JLabel("ONLINE RESERVATION");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setBounds(75, 25, 300, 35);
        panel.add(heading);

        JLabel subHeading = new JLabel("User Login");
        subHeading.setFont(new Font("Arial", Font.PLAIN, 17));
        subHeading.setBounds(175, 70, 150, 25);
        panel.add(subHeading);

        // Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(65, 125, 100, 25);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(165, 125, 200, 30);
        panel.add(usernameField);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(65, 175, 100, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(165, 175, 200, 30);
        panel.add(passwordField);

        // Login button
        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(100, 235, 110, 35);
        panel.add(loginButton);

        // Register Button
        JButton registerButton = new JButton("REGISTER");

        registerButton.setBounds(150, 280, 150, 35);

        panel.add(registerButton);

        // Open Registration Form
        registerButton.addActionListener(e -> new RegisterForm());


        // Clear button
        JButton clearButton = new JButton("CLEAR");
        clearButton.setBounds(230, 235, 110, 35);
        panel.add(clearButton);

        // Login action
        loginButton.addActionListener(e -> loginUser());

        // Clear action
        clearButton.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });

        // Register action
        registerButton.addActionListener(e -> new RegisterForm());

        add(panel);

        setVisible(true);
    }

    private void loginUser() {

        String username = usernameField.getText().trim();

        String password = new String(
                passwordField.getPassword()
        );

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password!"
            );

            return;
        }

        UserDAO userDAO = new UserDAO();

        boolean valid = userDAO.validateLogin(username, password);

        if (valid) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful!"
            );

            dispose();

            new Dashboard();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password!"
            );
        }
    }
}
