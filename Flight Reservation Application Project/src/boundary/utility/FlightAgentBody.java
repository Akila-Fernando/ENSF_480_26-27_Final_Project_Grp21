package boundary.utility;

import control.FlightAgentController;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

// Creates the three tabs used by the flight agent.
public class FlightAgentBody implements Body {
    private FlightAgentController controller;

    public FlightAgentBody(FlightAgentController controller) {
        this.controller = controller;
    }

    @Override
    public JPanel createBody() {
        // All three panels share the same flight agent controller.
        CustomersPanel customersPanel = new CustomersPanel(controller);
        ReservationsPanel reservationsPanel = new ReservationsPanel(controller);
        FlightSchedulePanel schedulePanel = new FlightSchedulePanel(controller);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Customers", customersPanel);
        tabs.addTab("Reservations", reservationsPanel);
        tabs.addTab("Flight Schedule", schedulePanel);

        // Refresh the selected tab so changes made in other tabs are reflected.
        tabs.addChangeListener(e -> {
            if (tabs.getSelectedIndex() == 0) {
                customersPanel.refreshTable();
            } else if (tabs.getSelectedIndex() == 1) {
                reservationsPanel.refreshTable();
            } else {
                schedulePanel.refreshTable();
            }
        });

        JPanel body = new JPanel(new BorderLayout());
        body.add(tabs, BorderLayout.CENTER);
        return body;
    }
}
