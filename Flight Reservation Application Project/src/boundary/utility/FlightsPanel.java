package boundary.utility;

import control.AdminController;
import entity.Aircraft;
import entity.Flight;
import entity.Route;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.table.DefaultTableModel;

public class FlightsPanel extends JPanel {
    private AdminController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private ArrayList<Flight> flights;

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final String[] STATUSES = {"Scheduled", "Delayed", "Cancelled"};

    public FlightsPanel(AdminController controller) {
        this.controller = controller;
        setupUI();
        refreshTable();
    }

    private void setupUI() {
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Flight", "Route", "Aircraft", "Departure", "Arrival", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");

        addButton.addActionListener(e -> addFlight());
        editButton.addActionListener(e -> editFlight());
        deleteButton.addActionListener(e -> deleteFlight());

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        add(buttons, BorderLayout.SOUTH);
    }

    public void refreshTable() {
        flights = controller.getAllFlights();
        tableModel.setRowCount(0);

        for (Flight f : flights) {
            Object[] row = {
                f.getFlightID(),
                f.getFlightName(),
                f.getRoute(),
                f.getAircraft(),
                f.getDepartureTime().format(FORMAT),
                f.getArrivalTime().format(FORMAT),
                f.getStatus()
            };
            tableModel.addRow(row);
        }
    }

    private void addFlight() {
        Flight flight = showFlightForm(null);
        if (flight == null) {
            return;
        }
        String error = controller.addFlight(flight);
        showResult(error, "Flight added.");
    }

    private void editFlight() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a flight first.");
            return;
        }
        Flight flight = showFlightForm(flights.get(row));
        if (flight == null) {
            return;
        }
        String error = controller.updateFlight(flight);
        showResult(error, "Flight updated.");
    }

    private void deleteFlight() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a flight first.");
            return;
        }
        Flight flight = flights.get(row);
        int choice = JOptionPane.showConfirmDialog(this,
                "Delete flight " + flight.getFlightName() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            String error = controller.deleteFlight(flight.getFlightID());
            showResult(error, "Flight deleted.");
        }
    }

    private void showResult(String error, String successMessage) {
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, successMessage);
            refreshTable();
        }
    }

    // Shows the add/edit form. Pass null to add a new flight.
    // Returns the filled-in flight, or null if the admin pressed Cancel.
    private Flight showFlightForm(Flight existing) {
        JTextField nameField = new JTextField();

        JComboBox<Route> routeBox = new JComboBox<>();
        for (Route r : controller.getAllRoutes()) {
            routeBox.addItem(r);
        }

        JComboBox<Aircraft> aircraftBox = new JComboBox<>();
        for (Aircraft a : controller.getAllAircraft()) {
            aircraftBox.addItem(a);
        }

        JSpinner departureSpinner = createDateSpinner();
        JSpinner arrivalSpinner = createDateSpinner();
        JComboBox<String> statusBox = new JComboBox<>(STATUSES);

        if (existing != null) {
            nameField.setText(existing.getFlightName());
            selectRoute(routeBox, existing.getRoute());
            selectAircraft(aircraftBox, existing.getAircraft());
            departureSpinner.setValue(toDate(existing.getDepartureTime()));
            arrivalSpinner.setValue(toDate(existing.getArrivalTime()));
            statusBox.setSelectedItem(existing.getStatus());
        }

        JPanel form = new JPanel(new GridLayout(0, 2, 5, 5));
        form.add(new JLabel("Flight name:"));
        form.add(nameField);
        form.add(new JLabel("Route:"));
        form.add(routeBox);
        form.add(new JLabel("Aircraft:"));
        form.add(aircraftBox);
        form.add(new JLabel("Departure:"));
        form.add(departureSpinner);
        form.add(new JLabel("Arrival:"));
        form.add(arrivalSpinner);
        form.add(new JLabel("Status:"));
        form.add(statusBox);

        String title = (existing == null) ? "Add Flight" : "Edit Flight";
        int choice = JOptionPane.showConfirmDialog(this, form, title, JOptionPane.OK_CANCEL_OPTION);
        if (choice != JOptionPane.OK_OPTION) {
            return null;
        }

        int id = (existing == null) ? 0 : existing.getFlightID();
        return new Flight(
                id,
                nameField.getText().trim(),
                (Route) routeBox.getSelectedItem(),
                (Aircraft) aircraftBox.getSelectedItem(),
                toLocalDateTime((Date) departureSpinner.getValue()),
                toLocalDateTime((Date) arrivalSpinner.getValue()),
                (String) statusBox.getSelectedItem());
    }

    private JSpinner createDateSpinner() {
        JSpinner spinner = new JSpinner(new SpinnerDateModel());
        spinner.setEditor(new JSpinner.DateEditor(spinner, "yyyy-MM-dd HH:mm"));
        return spinner;
    }

    private void selectRoute(JComboBox<Route> box, Route route) {
        if (route == null) {
            return;
        }
        for (int i = 0; i < box.getItemCount(); i++) {
            if (box.getItemAt(i).getRouteID() == route.getRouteID()) {
                box.setSelectedIndex(i);
            }
        }
    }

    private void selectAircraft(JComboBox<Aircraft> box, Aircraft aircraft) {
        if (aircraft == null) {
            return;
        }
        for (int i = 0; i < box.getItemCount(); i++) {
            if (box.getItemAt(i).getAircraftID() == aircraft.getAircraftID()) {
                box.setSelectedIndex(i);
            }
        }
    }

    // JSpinner uses Date, but our Flight uses LocalDateTime
    private Date toDate(LocalDateTime time) {
        return Date.from(time.atZone(ZoneId.systemDefault()).toInstant());
    }

    private LocalDateTime toLocalDateTime(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withSecond(0).withNano(0);
    }
}
