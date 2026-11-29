package boundary.utility;

import control.AdminController;
import entity.Route;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class RoutesPanel extends JPanel {
    private AdminController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private ArrayList<Route> routes;

    private static final String[] STATUSES = {"Active", "Inactive"};

    public RoutesPanel(AdminController controller) {
        this.controller = controller;
        setupUI();
        refreshTable();
    }

    private void setupUI() {
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Origin", "Destination", "Distance (km)", "Status"};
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

        addButton.addActionListener(e -> addRoute());
        editButton.addActionListener(e -> editRoute());
        deleteButton.addActionListener(e -> deleteRoute());

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        add(buttons, BorderLayout.SOUTH);
    }

    public void refreshTable() {
        routes = controller.getAllRoutes();
        tableModel.setRowCount(0);

        for (Route r : routes) {
            Object[] row = {r.getRouteID(), r.getOrigin(), r.getDestination(), r.getDistance(), r.getStatus()};
            tableModel.addRow(row);
        }
    }

    private void addRoute() {
        Route route = showRouteForm(null);
        if (route == null) {
            return;
        }
        String error = controller.addRoute(route);
        showResult(error, "Route added.");
    }

    private void editRoute() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a route first.");
            return;
        }
        Route route = showRouteForm(routes.get(row));
        if (route == null) {
            return;
        }
        String error = controller.updateRoute(route);
        showResult(error, "Route updated.");
    }

    private void deleteRoute() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a route first.");
            return;
        }
        Route route = routes.get(row);
        int choice = JOptionPane.showConfirmDialog(this,
                "Delete route " + route + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            String error = controller.deleteRoute(route.getRouteID());
            showResult(error, "Route deleted.");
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

    // Shows the add/edit form. Pass null to add a new route.
    // Returns the filled-in route, or null if the admin pressed Cancel.
    private Route showRouteForm(Route existing) {
        JTextField originField = new JTextField();
        JTextField destinationField = new JTextField();
        JTextField distanceField = new JTextField();
        JComboBox<String> statusBox = new JComboBox<>(STATUSES);

        if (existing != null) {
            originField.setText(existing.getOrigin());
            destinationField.setText(existing.getDestination());
            distanceField.setText(String.valueOf(existing.getDistance()));
            statusBox.setSelectedItem(existing.getStatus());
        }

        JPanel form = new JPanel(new GridLayout(0, 2, 5, 5));
        form.add(new JLabel("Origin:"));
        form.add(originField);
        form.add(new JLabel("Destination:"));
        form.add(destinationField);
        form.add(new JLabel("Distance (km):"));
        form.add(distanceField);
        form.add(new JLabel("Status:"));
        form.add(statusBox);

        String title = (existing == null) ? "Add Route" : "Edit Route";
        int choice = JOptionPane.showConfirmDialog(this, form, title, JOptionPane.OK_CANCEL_OPTION);
        if (choice != JOptionPane.OK_OPTION) {
            return null;
        }

        double distance;
        try {
            distance = Double.parseDouble(distanceField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Distance must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        int id = (existing == null) ? 0 : existing.getRouteID();
        return new Route(id, originField.getText().trim(), destinationField.getText().trim(),
                distance, (String) statusBox.getSelectedItem());
    }
}
