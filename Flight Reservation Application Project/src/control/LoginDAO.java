package control;

import entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {
    private final Connection connection;

    public LoginDAO() {
        connection = DatabaseManager.getInstance().getConnection();
    }

    // Look up the account and its role
    public User getUser(String username, String password) throws SQLException {
        if (connection == null) {
            throw new SQLException("Database connection is unavailable.");
        }

        String sql = """
                SELECT u.userID, u.username, u.firstName, u.lastName,
                    u.emailAddress, r.roleName
                FROM `User` u
                JOIN `Role` r ON u.roleID = r.roleID
                WHERE u.username = ?
                AND CAST(u.password AS BINARY) = CAST(? AS BINARY)
                """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getInt("userID"), rs.getString("username"),
                            "", rs.getString("firstName"), rs.getString("lastName"),
                            rs.getString("emailAddress"), rs.getString("roleName"));
                }
            }
        }

        return null;
    }
}