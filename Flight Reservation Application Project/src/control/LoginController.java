package control;

import entity.User;

import java.sql.SQLException;

public class LoginController {
    private final LoginDAO loginDAO;

    public LoginController() {
        loginDAO = new LoginDAO();
    }

    // Check the fields and authenticate the account
    public User login(String username, String password) throws SQLException {
        if (username == null || username.isBlank()
                || password == null || password.isEmpty()) {
            return null;
        }

        return loginDAO.getUser(username.trim(), password);
    }
}