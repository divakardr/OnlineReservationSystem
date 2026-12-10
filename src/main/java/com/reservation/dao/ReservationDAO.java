
package com.reservation.dao;

import com.reservation.database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import com.reservation.model.Reservation;

public class ReservationDAO {

    // 1. Find Train Name
    public String getTrainName(int trainNumber) {

        String sql = "SELECT train_name FROM trains WHERE train_number = ?";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            return null;
        }

        try (con;
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, trainNumber);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                return rs.getString("train_name");

            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    // 2. Save Reservation and Generate PNR
    public long bookReservation(
            String passengerName,
            int trainNumber,
            String trainName,
            String classType,
            String journeyDate,
            String source,
            String destination) {

        String sql = "INSERT INTO reservations " +
                "(passenger_name, train_number, train_name, " +
                "class_type, journey_date, source_station, " +
                "destination_station) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            return -1;
        }

        try (con;
             PreparedStatement pst = con.prepareStatement(
                     sql,
                     Statement.RETURN_GENERATED_KEYS
             )) {

            pst.setString(1, passengerName);

            pst.setInt(2, trainNumber);

            pst.setString(3, trainName);

            pst.setString(4, classType);

            pst.setDate(
                    5,
                    java.sql.Date.valueOf(journeyDate)
            );

            pst.setString(6, source);

            pst.setString(7, destination);

            int rows = pst.executeUpdate();

            if (rows > 0) {

                ResultSet rs = pst.getGeneratedKeys();

                if (rs.next()) {

                    return rs.getLong(1);
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return -1;
    }
    // Search ticket using PNR
    public Reservation getReservationByPNR(long pnr) {

        String sql = "SELECT * FROM reservations WHERE pnr = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setLong(1, pnr);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {

                        return new Reservation(
                                rs.getLong("pnr"),
                                rs.getString("passenger_name"),
                                rs.getInt("train_number"),
                                rs.getString("train_name"),
                                rs.getString("class_type"),
                                rs.getDate("journey_date").toString(),
                                rs.getString("source_station"),
                                rs.getString("destination_station")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Cancel ticket using PNR
    public boolean cancelReservation(long pnr) {

        String sql = "DELETE FROM reservations WHERE pnr = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setLong(1, pnr);

                int rows = pst.executeUpdate();

                return rows > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
