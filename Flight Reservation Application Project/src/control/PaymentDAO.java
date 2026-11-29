package control;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PaymentDAO {
    private final Connection connection;

    public PaymentDAO() {
        connection = DatabaseManager.getInstance().getConnection();
    }

    // Record a completed payment
    public void recordPayment(int reservationID, double amount, String method)
            throws SQLException {

        String sql = "INSERT INTO Payment (reservationID, amount, method, status) "
            + "VALUES (?, ?, ?, 'Completed')";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, reservationID);
            stmt.setDouble(2, amount);
            stmt.setString(3, method);
            
            stmt.executeUpdate();
        }
    }
}