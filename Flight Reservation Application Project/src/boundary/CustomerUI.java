package boundary;

import control.DatabaseManager;
import control.PromotionController;
import entity.User;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

@SuppressWarnings("serial")
public class CustomerUI extends JPanel {
    public CustomerUI(User user) {
        setLayout(new BorderLayout());

        JPanel heading = new JPanel(new BorderLayout());
        heading.add(createHeader(user), BorderLayout.NORTH);

        JPanel instructions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        instructions.setBackground(new Color(230, 236, 242));
        instructions.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        instructions.add(new JLabel("Choose a route and departure date to search for flights."));
        heading.add(instructions, BorderLayout.SOUTH);
        add(heading, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Book a Flight", new CustomerBookingUI(user));
        CustomerReservationsUI reservations = new CustomerReservationsUI(user);
        tabs.addTab("My Reservations", reservations);
        tabs.addChangeListener(event -> {
            if (tabs.getSelectedComponent() == reservations) {
                reservations.refreshReservations();
            }
        });
        PromotionController promotions = new PromotionController();
        tabs.addTab("Promotions", new PromotionNewsUI(promotions));
        add(tabs, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> {
            if (isShowing() && promotions.isPromotionReleaseDay()) {
                promotions.setShownForSession();
                JOptionPane.showMessageDialog(this, "This month's promotions are now available.",
                        "Promotion News", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    private JPanel createHeader(User user) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 60, 90));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Customer Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        JLabel welcome = new JLabel("Welcome, " + user.getFirstName());
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("SansSerif", Font.PLAIN, 14));
        ImageIcon airplane = new ImageIcon("images/airplane-icon.png");
        if (airplane.getIconWidth() > 0) {
            welcome.setIcon(airplane);
            welcome.setHorizontalTextPosition(SwingConstants.LEFT);
            welcome.setIconTextGap(10);
        }

        header.add(title, BorderLayout.WEST);
        header.add(welcome, BorderLayout.EAST);
        return header;
    }

    // Open the customer screen with a local test account
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            if (DatabaseManager.getInstance().getConnection() == null) {
                javax.swing.JOptionPane.showMessageDialog(
                        null, "Could not connect to the local flight database.");
                return;
            }

            User testUser = new User(1, "john_doe", "", "John", "Doe", "", "Customer");
            JFrame frame = new JFrame("Flight Reservation System - Customer");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new CustomerUI(testUser));
            frame.setSize(1000, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
