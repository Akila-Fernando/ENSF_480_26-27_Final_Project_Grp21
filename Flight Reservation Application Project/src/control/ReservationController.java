package control;

import java.sql.SQLException;
import java.util.Map;

import entity.Reservation;
import entity.User;

public class ReservationController {
    private final ReservationDAO reservationDAO;

    public ReservationController() {
        reservationDAO = new ReservationDAO();
    }

    // Load the user's reservations
    public void loadUserReservations(User user) {
        reservationDAO.loadUserReservations(user);
    }

    // Cancel a reservation for the signed-in user
    public boolean cancelReservation(User user, Reservation reservation) {
        return reservationDAO.cancelReservation(user, reservation);
    }

    // Save new reservations
    public void addReservations(Map<Integer, Reservation> reservations)
        throws SQLException {
        
        reservationDAO.addReservations(reservations);
    } 
}
