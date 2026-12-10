
package com.reservation.gui;

import com.reservation.dao.ReservationDAO;
import com.reservation.model.Reservation;

import javax.swing.*;
import java.awt.*;

public class CancellationForm extends JFrame {

    private JTextField pnrField;
    private JTextArea detailsArea;
    private JButton searchButton;
    private JButton cancelButton;

    private ReservationDAO reservationDAO;

    private long currentPNR = -1;

    public CancellationForm() {

        reservationDAO = new ReservationDAO();

        setTitle("Ticket Cancellation");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel heading = new JLabel(
                "TICKET CANCELLATION",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(100, 20, 350, 35);
        panel.add(heading);

        JLabel pnrLabel = new JLabel("Enter PNR Number:");
        pnrLabel.setBounds(50, 90, 150, 30);
        panel.add(pnrLabel);

        pnrField = new JTextField();
        pnrField.setBounds(200, 90, 180, 30);
        panel.add(pnrField);

        searchButton = new JButton("Search Ticket");
        searchButton.setBounds(390, 90, 120, 30);
        panel.add(searchButton);

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setBounds(50, 150, 450, 200);
        panel.add(scrollPane);

        cancelButton = new JButton("CANCEL TICKET");
        cancelButton.setBounds(140, 390, 150, 35);
        cancelButton.setEnabled(false);
        panel.add(cancelButton);

        JButton closeButton = new JButton("CLOSE");
        closeButton.setBounds(310, 390, 100, 35);
        panel.add(closeButton);

        searchButton.addActionListener(e -> searchTicket());

        cancelButton.addActionListener(e -> cancelTicket());

        closeButton.addActionListener(e -> dispose());

        add(panel);
        setVisible(true);
    }

    private void searchTicket() {

        String pnrText = pnrField.getText().trim();

        if (!pnrText.matches("\\d+")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid PNR number!"
            );
            return;
        }

        try {

            long pnr = Long.parseLong(pnrText);

            Reservation reservation =
                    reservationDAO.getReservationByPNR(pnr);

            if (reservation != null) {

                currentPNR = pnr;

                detailsArea.setText(
                        "PNR Number: " + reservation.getPnr() +
                                "\nPassenger Name: " + reservation.getPassengerName() +
                                "\nTrain Number: " + reservation.getTrainNumber() +
                                "\nTrain Name: " + reservation.getTrainName() +
                                "\nClass: " + reservation.getClassType() +
                                "\nJourney Date: " + reservation.getJourneyDate() +
                                "\nSource: " + reservation.getSource() +
                                "\nDestination: " + reservation.getDestination()
                );

                cancelButton.setEnabled(true);

            } else {

                currentPNR = -1;
                detailsArea.setText("");
                cancelButton.setEnabled(false);

                JOptionPane.showMessageDialog(
                        this,
                        "No ticket found with this PNR!"
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid PNR number!"
            );
        }
    }

    private void cancelTicket() {

        if (currentPNR == -1) {
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this ticket?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            boolean cancelled =
                    reservationDAO.cancelReservation(currentPNR);

            if (cancelled) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ticket cancelled successfully!"
                );

                currentPNR = -1;
                pnrField.setText("");
                detailsArea.setText("");
                cancelButton.setEnabled(false);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Cancellation failed. Please try again."
                );
            }
        }
    }
}