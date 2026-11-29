package boundary;

import control.AdminController;
import entity.User;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

public class AdminUI extends JPanel {
    private User user;
    private AdminController controller;

    private FlightsPanel flightsPanel;
    private RoutesPanel routesPanel;
    private AircraftPanel aircraftPanel;

    public AdminUI(User user) {
        this.user = user;
        this.controller = new AdminController();
        setupUI();
    }

    private void setupUI() {
        setLayout(new BorderLayout());
        add(createHeader(), BorderLayout.NORTH);

        flightsPanel = new FlightsPanel(controller);
        routesPanel = new RoutesPanel(controller);
        aircraftPanel = new AircraftPanel(controller);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Flights", flightsPanel);
        tabs.addTab("Routes", routesPanel);
        tabs.addTab("Aircraft", aircraftPanel);

        // reload the tab when the admin switches to it, so edits in other tabs show up
        tabs.addChangeListener(e -> {
            if (tabs.getSelectedIndex() == 0) {
                flightsPanel.refreshTable();
            } else if (tabs.getSelectedIndex() == 1) {
                routesPanel.refreshTable();
            } else {
                aircraftPanel.refreshTable();
            }
        });

        add(tabs, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 60, 90));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Admin Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        JPanel right = new JPanel();
        right.setOpaque(false);

        JLabel welcome = new JLabel("Welcome, " + user.getFirstName());
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JButton logoutButton = new JButton("Log out");
        logoutButton.addActionListener(e -> logout());

        right.add(welcome);
        right.add(logoutButton);

        header.add(title, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);
        return header;
    }

    private void logout() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?",
                "Log out", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            // switch this to the team's LoginUI once it's added
            SwingUtilities.getWindowAncestor(this).dispose();
        }
    }

    // run this to test the admin screens without logging in
    public static void main(String[] args) {
        User testAdmin = new User(1, "admin", "admin", "Noor", "Ali", "admin@test.com", "Admin");

        JFrame frame = new JFrame("Flight Reservation System - Admin");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 600);
        frame.setLocationRelativeTo(null);
        frame.setContentPane(new AdminUI(testAdmin));
        frame.setVisible(true);
    }
}
