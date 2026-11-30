package control;

import entity.Reservation;
import entity.User;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;

public class BookingController {
    private final Connection connection;
    private final ReservationDAO reservationDAO;
    private final PaymentDAO paymentDAO;
    private PaymentStrategy paymentStrategy;

    public BookingController() {
        connection = DatabaseManager.getInstance().getConnection();
        reservationDAO = new ReservationDAO();
        paymentDAO = new PaymentDAO();
    }

    // Set the payment method chosen at checkout
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    // Save the reservations and payment
    public boolean processBooking(User user, Map<Integer, Reservation> reservations,
        double totalPrice) {
        
        if (connection == null || user == null || reservations == null 
            || reservations.isEmpty()) {
            
            return false;
        }

        for (Reservation reservation : reservations.values()) {
            if (reservation == null || reservation.getUser() == null
                    || reservation.getUser().getUserID() != user.getUserID()) {
                return false;
            }
        }

        PaymentStrategy selectedPayment = paymentStrategy;

        if (selectedPayment == null || !selectedPayment.pay(totalPrice)) {
            return false;
        }

        try {
            if (!connection.getAutoCommit()) {
                return false;
            }

            connection.setAutoCommit(false);

        } catch (SQLException exception) {
            System.err.println("Error starting checkout: " + exception.getMessage());
            return false;
        }

        boolean transactionFinished = false;

        try {
            reservationDAO.addReservations(reservations);
            int reservationID = getInsertedReservationID();
            paymentDAO.recordPayment(reservationID, totalPrice,
                    selectedPayment.getMethodName());

            connection.commit();
            transactionFinished = true;

            for (Reservation reservation : reservations.values()){
                reservation.setStatus("Approved");
            }

            return true;

        } catch (SQLException | RuntimeException exception) {
            System.err.println("Error processing booking: " + exception.getMessage());

            try {
                connection.rollback();
                transactionFinished = true;

            } catch (SQLException rollbackError) {
                System.err.println("Error rolling back checkout: " + rollbackError.getMessage());
            }

            return false;

        } finally {
            if (transactionFinished) {
                try {
                    connection.setAutoCommit(true);
                } catch (SQLException resetError) {
                    System.err.println("Error restoring auto-commit: " + resetError.getMessage());
                }
            }
        }
    }

    // Get a reservation ID from this checkout
    private int getInsertedReservationID() throws SQLException {
        try (Statement stmt = connection.createStatement(); 
            ResultSet result = stmt.executeQuery("SELECT LAST_INSERT_ID()")) {

            if (result.next()) {
                int reservationID = result.getInt(1);
                if (reservationID > 0) {
                    return reservationID;
                }
            }
        }

        throw new SQLException("No reservation ID was found for the payment.");
    }
}