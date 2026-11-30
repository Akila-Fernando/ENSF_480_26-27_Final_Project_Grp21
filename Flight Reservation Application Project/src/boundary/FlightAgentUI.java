package boundary;

import boundary.utility.FlightAgentGuiFactory;
import boundary.utility.FlightAgentHeader;
import boundary.utility.Body;
import boundary.utility.Header;
import boundary.utility.MidSection;
import boundary.utility.UserGuiFactory;
import entity.User;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

// Main dashboard for the flight agent perspective.
public class FlightAgentUI extends JPanel {
    private User user;
    private UserGuiFactory factory;
    private Header header;
    private MidSection midSection;
    private Body body;

    private final Runnable onLogout;

    public FlightAgentUI(User user) {
        this(user, null);
    }

    public FlightAgentUI(User user, Runnable onLogout) {
        this.onLogout = onLogout;
        this.user = user;
        this.factory = new FlightAgentGuiFactory(user);

        // Use the Abstract Factory to create the matching dashboard components.
        this.header = factory.createHeader();
        this.midSection = factory.createMidSection();
        this.body = factory.createBody();

        if (header instanceof FlightAgentHeader) {
            ((FlightAgentHeader) header).setLogoutListener(e -> logout());
        }

        setupUI();
    }

    // Arrange the header and instructions above the dashboard tabs.
    private void setupUI() {
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new BorderLayout());
        top.add(header.createHeader(), BorderLayout.NORTH);
        top.add(midSection.createMidSection(), BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);
        add(body.createBody(), BorderLayout.CENTER);
    }

    private void logout() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?",
                "Log out", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            // Close the standalone window for now; integrate LoginUI later.
            if (onLogout != null) {
                onLogout.run();
            } else {
                SwingUtilities.getWindowAncestor(this).dispose();
            }
        }
    }

    // Run this method to test the flight agent dashboard without logging in.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        User testAgent = new User(2, "agent_smith", "", "Demo", "Agent", "agent@example.com", "FLIGHT_AGENT");

        JFrame frame = new JFrame("Flight Reservation System - FlightAgent");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 600);
        frame.setLocationRelativeTo(null);
        frame.setContentPane(new FlightAgentUI(testAgent));
        frame.setVisible(true);
        });
    }
}
