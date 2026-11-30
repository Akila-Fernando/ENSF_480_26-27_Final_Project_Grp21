package control;

import entity.Reservation;
import entity.Seat;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;

public class SeatsController {
    private final SeatDAO seatDAO;

    public SeatsController() {
        seatDAO = new SeatDAO();
    }

    // Update the seats for a booking
    public void updateSeats(Connection connection, Map<Integer, Reservation> reservations)
        throws SQLException {
            
        seatDAO.updateSeatAvailability(connection, reservations);
    }

    // Get the seats for a flight
    public ArrayList<Seat> getSeatsForFlight(int flightID) throws SQLException {
        ArrayList<Seat> seats = seatDAO.getSeatsForFlight(flightID);
        return seats;
    }
}