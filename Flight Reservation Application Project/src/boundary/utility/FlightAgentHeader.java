package boundary.utility;

import entity.User;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

// Displays the dashboard title, agent name, and logout button.
public class FlightAgentHeader implements Header {
    private User user;
    private JButton logoutButton;

    public FlightAgentHeader(User user) {
        this.user = user;
        this.logoutButton = new JButton("Log out");
    }

    // FlightAgentUI supplies the action to perform when the agent logs out.
    public void setLogoutListener(ActionListener listener) {
        logoutButton.addActionListener(listener);
    }

    @Override
    public JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 60, 90));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Flight Agent Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        JPanel right = new JPanel();
        right.setOpaque(false);

        JLabel welcome = new JLabel("Welcome, " + user.getFirstName());
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("SansSerif", Font.PLAIN, 14));

        right.add(welcome);
        right.add(logoutButton);

        header.add(title, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);
        return header;
    }
}
