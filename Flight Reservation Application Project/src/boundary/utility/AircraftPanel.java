package boundary.utility;

import control.AdminController;
import entity.Aircraft;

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

public class AircraftPanel extends JPanel {
    private AdminController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private ArrayList<Aircraft> aircraftList;

    private static final String[] HAUL_TYPES = {"Regional", "Short-haul", "Medium-haul", "Long-haul"};

    public AircraftPanel(AdminController controller) {
        this.controller = controller;
        setupUI();
        refreshTable();
    }

    private void setupUI() {
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Model", "Capacity", "Haul Type"};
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

        addButton.addActionListener(e -> addAircraft());
        editButton.addActionListener(e -> editAircraft());
        deleteButton.addActionListener(e -> deleteAircraft());

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        add(buttons, BorderLayout.SOUTH);
    }

    public void refreshTable() {
        aircraftList = controller.getAllAircraft();
        tableModel.setRowCount(0);

        for (Aircraft a : aircraftList) {
            Object[] row = {a.getAircraftID(), a.getModel(), a.getCapacity(), a.getHaulType()};
            tableModel.addRow(row);
        }
    }

    private void addAircraft() {
        Aircraft aircraft = showAircraftForm(null);
        if (aircraft == null) {
            return;
        }
        String error = controller.addAircraft(aircraft);
        showResult(error, "Aircraft added.");
    }

    private void editAircraft() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an aircraft first.");
            return;
        }
        Aircraft aircraft = showAircraftForm(aircraftList.get(row));
        if (aircraft == null) {
            return;
        }
        String error = controller.updateAircraft(aircraft);
        showResult(error, "Aircraft updated.");
    }

    private void deleteAircraft() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an aircraft first.");
            return;
        }
        Aircraft aircraft = aircraftList.get(row);
        int choice = JOptionPane.showConfirmDialog(this,
                "Delete aircraft " + aircraft.getModel() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            String error = controller.deleteAircraft(aircraft.getAircraftID());
            showResult(error, "Aircraft deleted.");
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

    // Shows the add/edit form. Pass null to add a new aircraft.
    // Returns the filled-in aircraft, or null if the admin pressed Cancel.
    private Aircraft showAircraftForm(Aircraft existing) {
        JTextField modelField = new JTextField();
        JTextField capacityField = new JTextField();
        JComboBox<String> haulBox = new JComboBox<>(HAUL_TYPES);

        if (existing != null) {
            modelField.setText(existing.getModel());
            capacityField.setText(String.valueOf(existing.getCapacity()));
            haulBox.setSelectedItem(existing.getHaulType());
        }

        JPanel form = new JPanel(new GridLayout(0, 2, 5, 5));
        form.add(new JLabel("Model:"));
        form.add(modelField);
        form.add(new JLabel("Capacity:"));
        form.add(capacityField);
        form.add(new JLabel("Haul type:"));
        form.add(haulBox);

        String title = (existing == null) ? "Add Aircraft" : "Edit Aircraft";
        int choice = JOptionPane.showConfirmDialog(this, form, title, JOptionPane.OK_CANCEL_OPTION);
        if (choice != JOptionPane.OK_OPTION) {
            return null;
        }

        int capacity;
        try {
            capacity = Integer.parseInt(capacityField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Capacity must be a whole number.", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        int id = (existing == null) ? 0 : existing.getAircraftID();
        return new Aircraft(id, modelField.getText().trim(), capacity, (String) haulBox.getSelectedItem());
    }
}
