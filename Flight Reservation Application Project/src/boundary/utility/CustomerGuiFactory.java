package boundary.utility;

import boundary.CustomerBookingUI;
import boundary.CustomerReservationsUI;
import boundary.PromotionNewsUI;
import control.PromotionController;
import entity.User;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;

public class CustomerGuiFactory extends UserGuiFactory {
    private final User user;
    private final Runnable logoutAction;
    private final PromotionController promotions;

    public CustomerGuiFactory(User user, Runnable logoutAction, PromotionController promotions) {
        this.user = user;
        this.logoutAction = logoutAction;
        this.promotions = promotions;
    }

    @Override
    public Header createHeader() {
        return this::buildHeader;
    }

    @Override
    public MidSection createMidSection() {
        return this::buildInstructions;
    }

    @Override
    public Body createBody() {
        return this::buildTabs;
    }

    private JPanel buildHeader() {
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
        JPanel account = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        account.setOpaque(false);
        account.add(welcome);

        if (logoutAction != null) {
            JButton logout = new JButton("Log out");
            logout.addActionListener(event -> {
                int answer = JOptionPane.showConfirmDialog(header, "Log out of your account?",
                        "Log out", JOptionPane.YES_NO_OPTION);
                if (answer == JOptionPane.YES_OPTION) {
                    logoutAction.run();
                }
            });
            account.add(logout);
        }

        header.add(account, BorderLayout.EAST);
        return header;
    }

    private JPanel buildInstructions() {
        JPanel instructions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        instructions.setBackground(new Color(230, 236, 242));
        instructions.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        instructions.add(new JLabel("Choose a route and departure date to search for flights."));
        return instructions;
    }

    private JPanel buildTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Book a Flight", new CustomerBookingUI(user));
        CustomerReservationsUI reservations = new CustomerReservationsUI(user);
        tabs.addTab("My Reservations", reservations);
        tabs.addChangeListener(event -> {
            if (tabs.getSelectedComponent() == reservations) {
                reservations.refreshReservations();
            }
        });
        tabs.addTab("Promotions", new PromotionNewsUI(promotions));
        JPanel body = new JPanel(new BorderLayout());
        body.add(tabs, BorderLayout.CENTER);
        return body;
    }
}
