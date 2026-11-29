package boundary.utility;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class AdminMidSection implements MidSection {

    @Override
    public JPanel createMidSection() {
        JPanel mid = new JPanel(new FlowLayout(FlowLayout.LEFT));
        mid.setBackground(new Color(230, 236, 242));
        mid.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        JLabel info = new JLabel("Manage flights, routes, and aircraft. Select a row to edit or delete it.");
        info.setFont(new Font("SansSerif", Font.PLAIN, 13));
        mid.add(info);
        return mid;
    }
}
