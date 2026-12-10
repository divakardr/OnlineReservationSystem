
package com.reservation.gui;

import com.reservation.dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class RegisterForm extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private UserDAO userDAO;

    public RegisterForm() {

        userDAO = new UserDAO();

        setTitle("User Registration");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel heading = new JLabel(
                "USER REGISTRATION",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(50, 25, 350, 35);
        panel.add(heading);

        // Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 100, 120, 30);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(180, 100, 200, 30);
        panel.add(usernameField);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 155, 120, 30);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(180, 155, 200, 30);
        panel.add(passwordField);

        // Confirm Password
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setBounds(50, 210, 130, 30);
        panel.add(confirmLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(180, 210, 200, 30);
        panel.add(confirmPasswordField);

        // Register Button
        JButton registerButton = new JButton("REGISTER");
        registerButton.setBounds(90, 280, 120, 35);
        panel.add(registerButton);

        // Clear Button
        JButton clearButton = new JButton("CLEAR");
        clearButton.setBounds(230, 280, 100, 35);
        panel.add(clearButton);

        registerButton.addActionListener(e -> registerUser());

        clearButton.addActionListener(e -> clearFields());

        add(panel);
        setVisible(true);
    }

    private void registerUser() {

        String username = usernameField.getText().trim();

        String password = new String(passwordField.getPassword());

        String confirmPassword =
                new String(confirmPasswordField.getPassword());

        // Check empty fields
        if (username.isEmpty() ||
                password.isEmpty() ||
                confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields!"
            );

            return;
        }

        // Username validation
        if (!username.matches("[a-zA-Z0-9_]{3,50}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username must contain 3-50 letters, numbers or underscores!"
            );

            return;
        }

        // Password validation
        if (password.length() < 6) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password must contain at least 6 characters!"
            );

            return;
        }

        // Confirm password
        if (!password.equals(confirmPassword)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Passwords do not match!"
            );

            return;
        }

        // Save user
        boolean success = userDAO.registerUser(username, password);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration Successful!"
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration failed! Username may already exist."
            );
        }
    }

    private void clearFields() {

        usernameField.setText("");
        passwordField.setText("");
        confirmPasswordField.setText("");
    }
}
