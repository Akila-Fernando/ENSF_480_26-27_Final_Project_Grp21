package boundary;

import control.ReservationController;
import entity.Flight;
import entity.Reservation;
import entity.Seat;
import entity.User;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

@SuppressWarnings("serial")
public class CustomerReservationsUI extends JPanel {
    private static final DateTimeFormatter FLIGHT_TIME =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    private final Runnable loadReservations;

    // Show and cancel the signed-in customer's reservations
    public CustomerReservationsUI(User user) {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        String[] columns = {"Booking ID", "Passenger", "Flight", "Departure",
                "Seat", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JLabel status = new JLabel();
        JButton refresh = new JButton("Refresh");
        JButton cancel = new JButton("Cancel Reservation");
        cancel.setEnabled(false);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttons.add(refresh);
        buttons.add(cancel);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(buttons, BorderLayout.CENTER);
        bottom.add(status, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);

        ReservationController controller = new ReservationController();
        List<Reservation> displayed = new ArrayList<>();

        loadReservations = () -> {
            controller.loadUserReservations(user);
            table.clearSelection();
            model.setRowCount(0);
            displayed.clear();

            for (Reservation reservation : user.getReservations()) {
                boolean returnLeg = reservation.getIsReturn();
                Flight flight = returnLeg
                        ? reservation.getReturnFlight() : reservation.getDepartureFlight();
                Seat seat = returnLeg
                        ? reservation.getReturnSeat() : reservation.getDepartureSeat();

                displayed.add(reservation);
                model.addRow(new Object[]{
                    reservation.getReservationId(),
                    reservation.getFirstName() + " " + reservation.getLastName(),
                    flight.getFlightName(),
                    flight.getDepartureTime().format(FLIGHT_TIME),
                    seat == null ? "Unassigned" : seat.getSeatNumber(),
                    reservation.getStatus()
                });
            }

            status.setText(displayed.isEmpty()
                    ? "No approved reservations to display."
                    : "Approved reservations: " + displayed.size());
        };

        table.getSelectionModel().addListSelectionListener(event ->
                cancel.setEnabled(table.getSelectedRow() >= 0));
        refresh.addActionListener(event -> loadReservations.run());
        cancel.addActionListener(event -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow < 0) {
                return;
            }

            Reservation reservation = displayed.get(table.convertRowIndexToModel(selectedRow));
            int answer = JOptionPane.showConfirmDialog(this,
                    "Cancel reservation " + reservation.getReservationId() + " for this flight leg?",
                    "Cancel Reservation", JOptionPane.YES_NO_OPTION);
            if (answer != JOptionPane.YES_OPTION) {
                return;
            }

            if (controller.cancelReservation(user, reservation)) {
                loadReservations.run();
                status.setText("Reservation " + reservation.getReservationId() + " canceled.");
            } else {
                status.setText("Could not cancel that reservation. Refresh and try again.");
            }
        });

    }

    public void refreshReservations() {
        loadReservations.run();
    }
}
