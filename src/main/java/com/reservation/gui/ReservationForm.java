
package com.reservation.gui;

import com.reservation.dao.ReservationDAO;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ReservationForm extends JFrame {

    private JTextField passengerField;
    private JTextField trainNumberField;
    private JTextField trainNameField;
    private JTextField dateField;
    private JTextField sourceField;
    private JTextField destinationField;

    private JComboBox<String> classBox;

    private ReservationDAO reservationDAO;

    public ReservationForm() {

        reservationDAO = new ReservationDAO();

        setTitle("Train Ticket Reservation");

        setSize(550, 550);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBackground(Color.WHITE);

        // Heading
        JLabel heading = new JLabel("TRAIN TICKET RESERVATION");

        heading.setFont(new Font("Arial", Font.BOLD, 21));

        heading.setBounds(100, 20, 350, 35);

        panel.add(heading);

        // Passenger Name
        addLabel(panel, "Passenger Name:", 60, 90);

        passengerField = addTextField(panel, 220, 90);

        // Train Number
        addLabel(panel, "Train Number:", 60, 140);

        trainNumberField = addTextField(panel, 220, 140);
        // Reduce the width to prevent overlapping
        trainNumberField.setBounds(220, 140, 150, 30);

        // Find Train Button
        JButton findButton = new JButton("Find Train");

        findButton.setBounds(390, 140, 110, 30);

        panel.add(findButton);

        // Train Name
        addLabel(panel, "Train Name:", 60, 190);

        trainNameField = addTextField(panel, 220, 190);

        trainNameField.setEditable(false);

        // Class Type
        addLabel(panel, "Class Type:", 60, 240);

        String[] classes = {
                "Sleeper",
                "AC 3 Tier",
                "AC 2 Tier",
                "AC First Class",
                "General"
        };

        classBox = new JComboBox<>(classes);

        classBox.setBounds(220, 240, 280, 30);

        panel.add(classBox);

        // Journey Date
        addLabel(panel, "Journey Date:", 60, 290);

        dateField = addTextField(panel, 220, 290);

        // Source
        addLabel(panel, "Source Station:", 60, 340);

        sourceField = addTextField(panel, 220, 340);

        // Destination
        addLabel(panel, "Destination:", 60, 390);

        destinationField = addTextField(panel, 220, 390);

        // Book Button
        JButton bookButton = new JButton("BOOK TICKET");

        bookButton.setBounds(160, 450, 140, 35);

        panel.add(bookButton);

        // Close Button
        JButton closeButton = new JButton("CLOSE");

        closeButton.setBounds(320, 450, 110, 35);

        panel.add(closeButton);

        // Find Train Action
        findButton.addActionListener(e -> findTrain());

        // Press Enter in train number field to find train
        trainNumberField.addActionListener(e -> findTrain());

        // Book Ticket Action
        bookButton.addActionListener(e -> bookTicket());

        closeButton.addActionListener(e -> dispose());

        add(panel);

        setVisible(true);
    }

    private void addLabel(JPanel panel, String text, int x, int y) {

        JLabel label = new JLabel(text);

        label.setBounds(x, y, 150, 30);

        label.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(label);
    }

    private JTextField addTextField(JPanel panel, int x, int y) {

        JTextField field = new JTextField();

        field.setBounds(x, y, 280, 30);

        panel.add(field);

        return field;
    }

    // Find Train Name
    private void findTrain() {

        System.out.println("Find Train button clicked!");

        String trainNumber = trainNumberField.getText().trim();

        if (trainNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Train Number!");
            return;
        }

        try {

            int number = Integer.parseInt(trainNumber);

            System.out.println("Searching train: " + number);

            String trainName = reservationDAO.getTrainName(number);

            if (trainName != null) {

                trainNameField.setText(trainName);

                JOptionPane.showMessageDialog(
                        this,
                        "Train Found: " + trainName
                );

                System.out.println("Train found: " + trainName);

            } else {

                trainNameField.setText("");

                JOptionPane.showMessageDialog(
                        this,
                        "Train not found in database!"
                );

                System.out.println("Train not found!");

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid numeric train number!"
            );

        }
    }

    // Book Ticket
    private void bookTicket() {

        String passenger = passengerField.getText().trim();

        String trainNumber = trainNumberField.getText().trim();

        String trainName = trainNameField.getText().trim();

        String classType = (String) classBox.getSelectedItem();

        String journeyDate = dateField.getText().trim();

        String source = sourceField.getText().trim();

        String destination = destinationField.getText().trim();

        // Empty Field Validation
        if (passenger.isEmpty() ||
                trainNumber.isEmpty() ||
                trainName.isEmpty() ||
                journeyDate.isEmpty() ||
                source.isEmpty() ||
                destination.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all required fields!"
            );

            return;
        }

        // Train Number Validation
        if (!trainNumber.matches("\\d+")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Train number must contain only digits!"
            );

            return;
        }

        // Date Validation
        LocalDate date;

        try {

            date = LocalDate.parse(journeyDate);

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter date in yyyy-MM-dd format!"
            );

            return;
        }

        if (date.isBefore(LocalDate.now())) {

            JOptionPane.showMessageDialog(
                    this,
                    "Journey date cannot be in the past!"
            );

            return;
        }

        // Station Validation
        if (source.equalsIgnoreCase(destination)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Source and destination cannot be the same!"
            );

            return;
        }

        int number = Integer.parseInt(trainNumber);

        // Save Reservation
        long pnr = reservationDAO.bookReservation(
                passenger,
                number,
                trainName,
                classType,
                journeyDate,
                source,
                destination
        );

        if (pnr != -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "TICKET BOOKED SUCCESSFULLY!\n\n" +
                            "Passenger: " + passenger +
                            "\nTrain: " + trainName +
                            "\nPNR Number: " + pnr +
                            "\nClass: " + classType +
                            "\nJourney Date: " + journeyDate +
                            "\nFrom: " + source +
                            "\nTo: " + destination,
                    "Booking Confirmation",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Booking failed! Please try again."
            );
        }
    }

    private void clearFields() {

        passengerField.setText("");

        trainNumberField.setText("");

        trainNameField.setText("");

        dateField.setText("");

        sourceField.setText("");

        destinationField.setText("");

        classBox.setSelectedIndex(0);
    }
}
