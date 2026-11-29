package boundary.utility;

import control.AdminController;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class AdminBody implements Body {
    private AdminController controller;

    public AdminBody(AdminController controller) {
        this.controller = controller;
    }

    @Override
    public JPanel createBody() {
        FlightsPanel flightsPanel = new FlightsPanel(controller);
        RoutesPanel routesPanel = new RoutesPanel(controller);
        AircraftPanel aircraftPanel = new AircraftPanel(controller);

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

        JPanel body = new JPanel(new BorderLayout());
        body.add(tabs, BorderLayout.CENTER);
        return body;
    }
}
