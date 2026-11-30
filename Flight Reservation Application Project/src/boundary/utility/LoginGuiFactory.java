package boundary.utility;

import control.LoginController;
import entity.User;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.sql.SQLException;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.util.function.Function;

public class LoginGuiFactory extends UserGuiFactory {
    private final Function<User, String> openDashboard;

    public LoginGuiFactory(Function<User, String> openDashboard) {
        this.openDashboard = openDashboard;
    }

    @Override
    public Header createHeader() {
        return this::buildHeader;
    }

    @Override
    public MidSection createMidSection() {
        return this::buildBanner;
    }

    @Override
    public Body createBody() {
        return this::buildForm;
    }

    private enum Role {
        CUSTOMER("Customer"),
        FLIGHT_AGENT("Flight Agent"),
        SYSTEM_ADMIN("System Administrator");

        private final String label;

        Role(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private JPanel buildHeader() {
        JLabel heading = new JLabel("Flight Reservation System");
        heading.setOpaque(true);
        heading.setBackground(new Color(30, 60, 90));
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JPanel header = new JPanel(new BorderLayout());
        header.add(heading, BorderLayout.CENTER);
        return header;
    }

    private JPanel buildBanner() {
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBorder(BorderFactory.createEmptyBorder(14, 16, 0, 16));
        ImageIcon photo = new ImageIcon("images/login-banner.jpg");
        if (photo.getIconWidth() > 0) {
            Image scaled = photo.getImage().getScaledInstance(640, -1, Image.SCALE_SMOOTH);
            JLabel banner = new JLabel(new ImageIcon(scaled));
            banner.setPreferredSize(new java.awt.Dimension(640, 200));
            imagePanel.add(banner, BorderLayout.CENTER);
        }
        return imagePanel;
    }

    private JPanel buildForm() {
        JPanel content = new JPanel(new BorderLayout(0, 16));
        content.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JTextField username = new JTextField(18);
        JPasswordField password = new JPasswordField(18);
        JComboBox<Role> roles = new JComboBox<>(Role.values());
        JButton signIn = new JButton("Sign In");
        JLabel status = new JLabel("Enter your account details and select your role.");

        JPanel fields = new JPanel(new GridLayout(0, 2, 10, 8));
        fields.add(new JLabel("Role"));
        fields.add(roles);
        fields.add(new JLabel("Username"));
        fields.add(username);
        fields.add(new JLabel("Password"));
        fields.add(password);
        fields.add(new JLabel());
        fields.add(signIn);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.CENTER));
        form.add(fields);
        content.add(form, BorderLayout.CENTER);
        content.add(status, BorderLayout.SOUTH);

        signIn.addActionListener(
                event -> signIn(username.getText(), password, (Role) roles.getSelectedItem(), status));
        password.addActionListener(event -> signIn.doClick());
        return content;
    }

    // Authenticate the user and open the matching dashboard
    private void signIn(String username, JPasswordField passwordField,
            Role role, JLabel status) {
        char[] password = passwordField.getPassword();
        User user;
        try {
            user = new LoginController().login(username, new String(password));
        } catch (SQLException exception) {
            status.setText("Could not connect to the account database.");
            return;
        } finally {
            Arrays.fill(password, '\0');
            passwordField.setText("");
        }

        if (user == null) {
            status.setText("Enter a valid username and password.");
            return;
        }

        if (!role.name().equals(user.getRoleName())) {
            status.setText("The selected role does not match this account.");
            return;
        }

        String message = openDashboard.apply(user);
        if (message != null) {
            status.setText(message);
        }
    }
}
