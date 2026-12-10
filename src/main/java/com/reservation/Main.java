
package com.reservation;

import com.reservation.gui.LoginForm;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new LoginForm();

        });
    }
}
