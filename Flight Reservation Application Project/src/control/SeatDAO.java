package control;

import entity.Reservation;
import entity.Seat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;

public class SeatDAO {
    // Get the seats for a flight
    public ArrayList<Seat> getSeatsForFlight(int flightID) throws SQLException {
        ArrayList<Seat> seats = new ArrayList<>();

        Connection connection = DatabaseManager.getInstance().getConnection();

        if (connection == null) {
            throw new SQLException("Database connection is unavailable.");
        }

        String sql = """
                SELECT s.seatID, s.seatNumber, s.class, s.price, s.isAvailable
                FROM Seat s
                JOIN FlightSeat fs ON s.seatID = fs.seatID
                WHERE fs.flightID = ?
                """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, flightID);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Seat seat = new Seat(rs.getInt("seatID"), rs.getString("seatNumber"),
                            rs.getString("class"), rs.getDouble("price"),
                            rs.getBoolean("isAvailable"));
                    seats.add(seat);
                }
            }
        }

        return seats;
    }

    // Mark selected seats as taken
    public void updateSeatAvailability(Connection connection, Map<Integer, Reservation> reservations) 
        throws SQLException {
        
            String sql = """
                UPDATE Seat s
                JOIN FlightSeat fs ON s.seatID = fs.seatID
                SET s.isAvailable = FALSE
                WHERE fs.flightID = ? AND s.seatID = ? AND s.isAvailable = TRUE
                """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            for (Reservation res : reservations.values()) {
                
                // Departure seat
                if (res.getDepartureSeat() != null) {
                    stmt.setInt(1, res.getDepartureFlight().getFlightID());
                    stmt.setInt(2, res.getDepartureSeat().getSeatId());

                    if (stmt.executeUpdate() != 1) {
                        throw new SQLException("The departure seat is unavailable.");
                    }
                }

                // Return seat
                if (res.getReturnFlight() != null && res.getReturnSeat() != null) {
                    stmt.setInt(1, res.getReturnFlight().getFlightID());
                    stmt.setInt(2, res.getReturnSeat().getSeatId());

                    if (stmt.executeUpdate() != 1) {
                        throw new SQLException("The return seat is unavailable.");
                    }
                }
            }
        }
    }
}