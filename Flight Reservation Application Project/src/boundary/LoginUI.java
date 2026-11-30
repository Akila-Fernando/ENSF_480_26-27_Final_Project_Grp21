package boundary;

import boundary.utility.LoginGuiFactory;
import boundary.utility.UserGuiFactory;
import entity.User;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

@SuppressWarnings("serial")
public class LoginUI extends JPanel {
    public LoginUI(JFrame window) {
        super(new BorderLayout());

        UserGuiFactory factory = new LoginGuiFactory(user -> openDashboard(window, user));
        JPanel top = new JPanel(new BorderLayout());
        top.add(factory.createHeader().createHeader(), BorderLayout.NORTH);
        top.add(factory.createMidSection().createMidSection(), BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);
        add(factory.createBody().createBody(), BorderLayout.CENTER);
    }

    private String openDashboard(JFrame window, User user) {
        JPanel dashboard;
        String roleName;
        switch (user.getRoleName()) {
            case "CUSTOMER" -> {
                dashboard = new CustomerUI(user, () -> showLogin(window));
                roleName = "Customer";
            }
            case "SYSTEM_ADMIN" -> {
                dashboard = new AdminUI(user, () -> showLogin(window));
                roleName = "System Administrator";
            }
            case "FLIGHT_AGENT" -> {
                dashboard = new FlightAgentUI(user, () -> showLogin(window));
                roleName = "Flight Agent";
            }
            default -> {
                return "This account's role is unavailable.";
            }
        }

        window.setTitle("Flight Reservation System - " + roleName);
        window.setContentPane(dashboard);
        window.setSize(1000, 600);
        window.setLocationRelativeTo(null);
        window.revalidate();
        window.repaint();
        return null;
    }

    private static void showLogin(JFrame window) {
        window.setTitle("Flight Reservation System - Sign In");
        window.setContentPane(new LoginUI(window));
        window.setSize(760, 510);
        window.setLocationRelativeTo(null);
        window.revalidate();
        window.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Flight Reservation System - Sign In");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            showLogin(window);
            window.setVisible(true);
        });
    }
}
