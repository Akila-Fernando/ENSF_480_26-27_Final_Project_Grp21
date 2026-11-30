package boundary;

import boundary.utility.CustomerGuiFactory;
import boundary.utility.UserGuiFactory;
import control.DatabaseManager;
import control.PromotionController;
import entity.User;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

@SuppressWarnings("serial")
public class CustomerUI extends JPanel {
    public CustomerUI(User user) {
        this(user, null);
    }

    public CustomerUI(User user, Runnable logoutAction) {
        super(new BorderLayout());

        PromotionController promotions = new PromotionController();
        UserGuiFactory factory = new CustomerGuiFactory(user, logoutAction, promotions);
        JPanel heading = new JPanel(new BorderLayout());
        heading.add(factory.createHeader().createHeader(), BorderLayout.NORTH);
        heading.add(factory.createMidSection().createMidSection(), BorderLayout.SOUTH);
        add(heading, BorderLayout.NORTH);
        add(factory.createBody().createBody(), BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> {
            if (isShowing() && promotions.isPromotionReleaseDay()) {
                promotions.setShownForSession();
                JOptionPane.showMessageDialog(this, "This month's promotions are now available.",
                        "Promotion News", JOptionPane.INFORMATION_MESSAGE);
            }
        });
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
