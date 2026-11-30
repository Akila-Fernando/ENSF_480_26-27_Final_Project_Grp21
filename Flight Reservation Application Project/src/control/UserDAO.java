package control;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import entity.User;

public class UserDAO {
	private final Connection connection;
	
	public UserDAO() {
		this.connection = DatabaseManager.getInstance().getConnection();
	}
	
    public List<User> getAllCustomers() {
        List<User> customers = new ArrayList<>();

        String query = """
                SELECT u.userID, u.username, u.password,
                       u.firstName, u.lastName, u.emailAddress, u.address, u.dateOfBirth,
                       r.roleName
                FROM User u
                JOIN Role r ON u.roleID = r.roleID
                WHERE r.roleName = 'CUSTOMER'
                """;

        try (PreparedStatement stmt = connection.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                User user = new User(
                        rs.getInt("userID"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("emailAddress"),
                        rs.getString("roleName")
                );
                user.setAddress(rs.getString("address"));
                if (rs.getDate("dateOfBirth") != null) user.setDateOfBirth(rs.getDate("dateOfBirth").toLocalDate().format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-uuuu")));
                customers.add(user);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to load customers", e);
        }

        return customers;
    }

    
    public void updateCustomerProfile(User u) {

        String sql = """
            UPDATE User
            SET firstName = ?,
                lastName = ?,
                username = ?,
                password = ?,
                emailAddress = ?,
                address = ?, dateOfBirth = ?
            WHERE userID = ? AND roleID = (SELECT roleID FROM Role WHERE roleName = 'CUSTOMER')
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, u.getFirstName());
            ps.setString(2, u.getLastName());
            ps.setString(3, u.getUsername());
            ps.setString(4, u.getPassword());
            ps.setString(5, u.getEmailAddress());
            ps.setString(6, u.getAddress());
            ps.setDate(7, u.getDateOfBirth() == null ? null : new java.sql.Date(u.getDateOfBirth().getTime()));
            ps.setInt(8, u.getUserID());

            int count = ps.executeUpdate();
            if (count == 0)
                throw new RuntimeException("No rows updated");
        } catch (SQLException e) {
            throw new RuntimeException("Customer update failed: " + e.getMessage(), e);
        }
    }

	public void addCustomer(String first, String last, String username, String password, String email, String address, LocalDate dob) {
		String sql = "INSERT INTO `User` (username, password, firstName, lastName, emailAddress, address, dateOfBirth, roleID)\r\n"
				+ "	VALUES (?, ?, ?, ?, ?, ?, ?, (SELECT roleID FROM Role WHERE roleName = 'CUSTOMER'))";
	   try (PreparedStatement stmt = connection.prepareStatement(sql)) {
	       stmt.setString(1, username);
	       stmt.setString(2, password);
	       stmt.setString(3, first);
	       stmt.setString(4, last);
	       stmt.setString(5, email);
	       stmt.setString(6, address);
	       stmt.setDate(7, java.sql.Date.valueOf(dob));
	       stmt.executeUpdate();
	   } catch (SQLException e) {
		   throw new RuntimeException("Add customer failed: " + e.getMessage(), e);
	   }
	}
	
	public void deleteUser(int userID) {
        String sql = "DELETE FROM User WHERE userID = ? AND roleID = (SELECT roleID FROM Role WHERE roleName = 'CUSTOMER')";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, userID);
            if (stmt.executeUpdate() != 1) throw new IllegalStateException("Customer not found");
        } catch (SQLException e) {
            throw new RuntimeException("Customer deletion failed", e);
        }
    }
}
