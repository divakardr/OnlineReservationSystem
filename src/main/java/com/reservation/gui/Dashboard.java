
package com.reservation.gui;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Reservation Dashboard");

        setSize(600, 400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(4, 1, 10, 10));

        panel.setBackground(Color.WHITE);

        JLabel heading = new JLabel(
                "Welcome to Online Reservation System",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JButton bookButton = new JButton("Book Ticket");
        bookButton.addActionListener(e -> {

            new ReservationForm();

        });

        JButton cancelButton = new JButton("Cancel Ticket");
        cancelButton.addActionListener(e -> new CancellationForm());

        JButton logoutButton = new JButton("Logout");

        panel.add(heading);

        panel.add(bookButton);

        panel.add(cancelButton);

        panel.add(logoutButton);

        logoutButton.addActionListener(e -> {

            dispose();

            new LoginForm();

        });

        add(panel);

        setVisible(true);
    }
}
