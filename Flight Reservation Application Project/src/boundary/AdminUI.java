package boundary;

import boundary.utility.AdminGuiFactory;
import boundary.utility.AdminHeader;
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

public class AdminUI extends JPanel {
    private User user;
    private UserGuiFactory factory;
    private Header header;
    private MidSection midSection;
    private Body body;

    public AdminUI(User user) {
        this(user, null);
    }

    public AdminUI(User user, Runnable logoutAction) {
        this.user = user;
        this.factory = new AdminGuiFactory(user);

        this.header = factory.createHeader();
        this.midSection = factory.createMidSection();
        this.body = factory.createBody();

        if (header instanceof AdminHeader) {
            ((AdminHeader) header).setLogoutListener(e -> logout(logoutAction));
        }

        setupUI();
    }

    private void setupUI() {
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new BorderLayout());
        top.add(header.createHeader(), BorderLayout.NORTH);
        top.add(midSection.createMidSection(), BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);
        add(body.createBody(), BorderLayout.CENTER);
    }

    private void logout(Runnable logoutAction) {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?",
                "Log out", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            if (logoutAction != null) {
                logoutAction.run();
            } else {
                java.awt.Window window = SwingUtilities.getWindowAncestor(this);
                if (window != null) {
                    window.dispose();
                }
            }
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
