package boundary;

import boundary.utility.DateValidator;
import control.BookingController;
import control.CreditCardPayment;
import control.DatabaseManager;
import control.PayPalPayment;
import control.PaymentStrategy;
import control.FlightController;
import control.PromotionController;
import control.ReservationController;
import control.RouteController;
import control.SeatsController;
import entity.Airline;
import entity.Flight;
import entity.Promotion;
import entity.Reservation;
import entity.Seat;
import entity.User;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

@SuppressWarnings("serial")
public class CustomerUI extends JPanel {
    private static final DateTimeFormatter FLIGHT_TIME =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private Flight selectedFlight;
    private Seat selectedSeat;
    private Flight selectedReturnFlight;
    private Seat selectedReturnSeat;
    private boolean roundTripSearch;

    private record FlightOption(Flight flight, boolean returnLeg) {}

    public CustomerUI(User user) {
        setLayout(new BorderLayout());

        JPanel heading = new JPanel(new BorderLayout());
        heading.add(createHeader(user), BorderLayout.NORTH);

        JPanel instructions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        instructions.setBackground(new Color(230, 236, 242));
        instructions.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        instructions.add(new JLabel("Choose a route and departure date to search for flights."));
        heading.add(instructions, BorderLayout.SOUTH);
        add(heading, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Book a Flight", createBookingPanel(user));
        addReservationsTab(tabs, user);
        PromotionController promotions = new PromotionController();
        tabs.addTab("Promotions", createPromotionsPanel(promotions));
        add(tabs, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> {
            if (isShowing() && promotions.isPromotionReleaseDay()) {
                promotions.setShownForSession();
                JOptionPane.showMessageDialog(this, "This month's promotions are now available.",
                        "Promotion News", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    private JPanel createHeader(User user) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 60, 90));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Customer Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        JLabel welcome = new JLabel("Welcome, " + user.getFirstName());
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("SansSerif", Font.PLAIN, 14));

        header.add(title, BorderLayout.WEST);
        header.add(welcome, BorderLayout.EAST);
        return header;
    }

    private JPanel createBookingPanel(User user) {
        JPanel bookingPanel = new JPanel(new BorderLayout(8, 8));
        bookingPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        RouteController routes = new RouteController();
        JComboBox<String> from = new JComboBox<>(routes.getOrigins());
        JComboBox<String> to = new JComboBox<>(routes.getDestinations());
        JComboBox<String> tripType = new JComboBox<>(new String[]{"One-way", "Round Trip"});
        JTextField dateField = new JTextField();
        JTextField returnDateField = new JTextField();
        returnDateField.setEnabled(false);
        JButton searchButton = new JButton("Search Flights");
        JLabel status = new JLabel("Choose a route and departure date.");

        JPanel form = new JPanel(new GridLayout(0, 2, 5, 5));
        form.add(new JLabel("Trip type"));
        form.add(tripType);
        form.add(new JLabel("From"));
        form.add(from);
        form.add(new JLabel("To"));
        form.add(to);
        form.add(new JLabel("Departure date (DD-MM-YYYY)"));
        form.add(dateField);
        form.add(new JLabel("Return date (DD-MM-YYYY)"));
        form.add(returnDateField);
        form.add(new JLabel());
        form.add(searchButton);

        bookingPanel.add(form, BorderLayout.NORTH);

        String[] columns = {"Leg", "Flight", "Departure", "Arrival", "Status"};
        DefaultTableModel results = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(results);
        table.setFillsViewportHeight(true);
        bookingPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        List<FlightOption> matchingFlights = new ArrayList<>();
        JButton selectFlight = new JButton("Select Flight");
        selectFlight.setEnabled(false);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttons.add(selectFlight);
        JButton checkout = new JButton("Continue to Payment");
        checkout.addActionListener(event -> checkout(user, status));
        buttons.add(checkout);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(buttons, BorderLayout.CENTER);
        bottom.add(status, BorderLayout.SOUTH);
        bookingPanel.add(bottom, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(event ->
                selectFlight.setEnabled(table.getSelectedRow() >= 0));
        selectFlight.addActionListener(event -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int modelRow = table.convertRowIndexToModel(selectedRow);
                chooseSeat(matchingFlights.get(modelRow), status);
            }
        });

        Runnable clearSearch = () -> {
            table.clearSelection();
            results.setRowCount(0);
            matchingFlights.clear();
            clearSelectedSeats();
        };

        tripType.addActionListener(event -> {
            returnDateField.setEnabled("Round Trip".equals(tripType.getSelectedItem()));
            clearSearch.run();
            status.setText("Search for flights for the selected trip type.");
        });

        searchButton.addActionListener(event -> {
            clearSearch.run();
            roundTripSearch = "Round Trip".equals(tripType.getSelectedItem());
            String origin = (String) from.getSelectedItem();
            String destination = (String) to.getSelectedItem();
            String date = dateField.getText().trim();

            if (origin == null || destination == null
                    || origin.equalsIgnoreCase(destination)) {
                status.setText("Choose two different cities.");
                return;
            }

            if (!DateValidator.validateDate(date)) {
                status.setText("Enter a valid departure date today or later.");
                return;
            }

            String returnDate = returnDateField.getText().trim();
            if (roundTripSearch) {
                if (!DateValidator.validateDate(returnDate)) {
                    status.setText("Enter a valid return date today or later.");
                    return;
                }

                DateTimeFormatter inputDate = DateTimeFormatter.ofPattern("dd-MM-uuuu");
                if (LocalDate.parse(returnDate, inputDate).isBefore(LocalDate.parse(date, inputDate))) {
                    status.setText("The return date must be on or after departure.");
                    return;
                }
            }

            new FlightController().loadAllFlights();
            Airline airline = Airline.getInstance();
            List<Flight> departures = airline.searchFlights(origin, destination, date);
            List<Flight> returns = roundTripSearch
                    ? airline.searchFlights(destination, origin, returnDate) : List.of();

            addFlightResults(results, matchingFlights, departures, false);
            addFlightResults(results, matchingFlights, returns, true);

            status.setText(roundTripSearch
                    ? "Outbound flights: " + departures.size() + " | Return flights: " + returns.size()
                    : "Matching flights: " + departures.size());
        });

        return bookingPanel;
    }

    private void clearSelectedSeats() {
        selectedFlight = null;
        selectedSeat = null;
        selectedReturnFlight = null;
        selectedReturnSeat = null;
    }

    // Add one leg's flights to the search table
    private void addFlightResults(DefaultTableModel model, List<FlightOption> options,
            List<Flight> flights, boolean returnLeg) {
        for (Flight flight : flights) {
            options.add(new FlightOption(flight, returnLeg));
            model.addRow(new Object[]{
                returnLeg ? "Return" : "Outbound",
                flight.getFlightName(),
                flight.getDepartureTime().format(FLIGHT_TIME),
                flight.getArrivalTime().format(FLIGHT_TIME),
                flight.getStatus()
            });
        }
    }

    // Load and choose an available seat for the selected flight
    private void chooseSeat(FlightOption option, JLabel status) {
        Flight flight = option.flight();
        if (!"Scheduled".equalsIgnoreCase(flight.getStatus())) {
            status.setText("This flight is not open for booking.");
            return;
        }

        List<Seat> availableSeats;
        try {
            availableSeats = new SeatsController().getSeatsForFlight(flight.getFlightID())
                    .stream().filter(Seat::getAvailability).toList();
        } catch (SQLException exception) {
            status.setText("Could not load seats for this flight.");
            return;
        }

        if (availableSeats.isEmpty()) {
            status.setText("No seats are available on " + flight.getFlightName() + ".");
            return;
        }

        JComboBox<String> seatOptions = new JComboBox<>();
        for (Seat seat : availableSeats) {
            seatOptions.addItem(String.format(Locale.CANADA, "%s | %s | $%.2f",
                    seat.getSeatNumber(), seat.getSeatClass(), seat.getSeatPrice()));
        }

        int choice = JOptionPane.showConfirmDialog(this, seatOptions,
                "Choose a seat on " + flight.getFlightName(),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice == JOptionPane.OK_OPTION) {
            Seat seat = availableSeats.get(seatOptions.getSelectedIndex());
            if (option.returnLeg()) {
                selectedReturnFlight = flight;
                selectedReturnSeat = seat;
            } else {
                selectedFlight = flight;
                selectedSeat = seat;
            }

            String outbound = selectedFlight == null ? "Choose a seat"
                    : selectedFlight.getFlightName() + " " + selectedSeat.getSeatNumber();
            String inbound = selectedReturnFlight == null ? "Choose a seat"
                    : selectedReturnFlight.getFlightName() + " " + selectedReturnSeat.getSeatNumber();
            status.setText(roundTripSearch ? "Outbound: " + outbound + " | Return: " + inbound
                    : "Selected " + outbound + ".");
        }
    }

    // Collect passenger details and save the booking
    private void checkout(User user, JLabel status) {
        if (selectedFlight == null || selectedSeat == null) {
            status.setText("Select a flight and seat first.");
            return;
        }

        if (roundTripSearch && (selectedReturnFlight == null || selectedReturnSeat == null)) {
            status.setText("Select a return flight and seat before checkout.");
            return;
        }

        Flight flight = selectedFlight;
        Seat seat = selectedSeat;
        if (roundTripSearch && selectedReturnFlight.getDepartureTime().isBefore(flight.getArrivalTime())) {
            status.setText("Choose a return flight that departs after your outbound flight arrives.");
            return;
        }

        String returnSummary = roundTripSearch
                ? selectedReturnFlight.getFlightName() + " | " + selectedReturnSeat.getSeatNumber()
                : null;
        double total = seat.getSeatPrice();
        if (roundTripSearch) {
            total += selectedReturnSeat.getSeatPrice();
        }
        String totalText = String.format(Locale.CANADA, "$%.2f", total);
        JTextField firstName = new JTextField(user.getFirstName(), 16);
        JTextField lastName = new JTextField(user.getLastName(), 16);
        JTextField birthDate = new JTextField(16);
        JComboBox<String> method = new JComboBox<>(new String[]{"Credit Card", "PayPal"});
        JPanel details = new JPanel(new GridLayout(0, 2, 5, 5));
        details.add(new JLabel("Flight and seat"));
        details.add(new JLabel(flight.getFlightName() + " | " + seat.getSeatNumber()));
        if (roundTripSearch) {
            details.add(new JLabel("Return flight and seat"));
            details.add(new JLabel(returnSummary));
        }
        details.add(new JLabel("Passenger first name"));
        details.add(firstName);
        details.add(new JLabel("Passenger last name"));
        details.add(lastName);
        details.add(new JLabel("Date of birth (DD-MM-YYYY)"));
        details.add(birthDate);
        details.add(new JLabel("Payment method"));
        details.add(method);
        details.add(new JLabel("Demo total"));
        details.add(new JLabel(totalText));

        int answer = JOptionPane.showConfirmDialog(this, details, "Booking Details",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (answer != JOptionPane.OK_OPTION) {
            return;
        }

        String first = firstName.getText().trim();
        String last = lastName.getText().trim();
        String birth = birthDate.getText().trim();
        if (first.isEmpty() || first.length() > 30 || last.isEmpty() || last.length() > 30
                || !DateValidator.validateFormDate(birth)) {
            status.setText("Enter valid passenger names and a valid date of birth.");
            return;
        }

        PaymentStrategy payment = choosePayment((String) method.getSelectedItem(), totalText);
        if (payment == null) {
            return;
        }

        Reservation reservation = new Reservation(user, flight, first, last, birth);
        reservation.setDepartureSeat(seat);
        if (roundTripSearch) {
            reservation.setReturnFlight(selectedReturnFlight);
            reservation.setReturnSeat(selectedReturnSeat);
        }

        BookingController booking = new BookingController();
        booking.setPaymentStrategy(payment);
        if (!booking.processBooking(user, Map.of(1, reservation), total)) {
            status.setText("Booking failed. Check your demo payment details and seat availability.");
            return;
        }

        clearSelectedSeats();
        String confirmation = "Booked " + flight.getFlightName() + ", seat "
                + seat.getSeatNumber() + " for " + first + " " + last + ".";
        if (returnSummary != null) {
            confirmation += " Return: " + returnSummary + ".";
        }
        status.setText(confirmation);
        JOptionPane.showMessageDialog(this, confirmation + "\nTotal: " + totalText
                + " (" + payment.getMethodName() + ")", "Booking Confirmed",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Collect test information for the chosen payment strategy
    private PaymentStrategy choosePayment(String method, String totalText) {
        if ("PayPal".equals(method)) {
            String email = JOptionPane.showInputDialog(this,
                    "Enter a demo PayPal email to approve " + totalText + ".");
            return email == null ? null : new PayPalPayment(email.trim(), true);
        }

        JTextField number = new JTextField(16);
        JTextField expiry = new JTextField(5);
        JTextField cvv = new JTextField(3);
        JPanel card = new JPanel(new GridLayout(0, 2, 5, 5));
        card.add(new JLabel("Demo card number"));
        card.add(number);
        card.add(new JLabel("Expiry (MM/YY)"));
        card.add(expiry);
        card.add(new JLabel("Demo CVV"));
        card.add(cvv);
        int answer = JOptionPane.showConfirmDialog(this, card,
                "Simulate Card Payment " + totalText,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (answer != JOptionPane.OK_OPTION) {
            return null;
        }
        return new CreditCardPayment(number.getText().trim(), expiry.getText().trim(),
                cvv.getText().trim());
    }

    // Show and cancel the signed-in customer's reservations
    private void addReservationsTab(JTabbedPane tabs, User user) {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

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
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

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
        panel.add(bottom, BorderLayout.SOUTH);

        ReservationController controller = new ReservationController();
        List<Reservation> displayed = new ArrayList<>();

        Runnable loadReservations = () -> {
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

        tabs.addTab("My Reservations", panel);
        tabs.addChangeListener(event -> {
            if (tabs.getSelectedComponent() == panel) {
                loadReservations.run();
            }
        });
    }

    // Show this month's promotion news
    private JPanel createPromotionsPanel(PromotionController promotions) {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        String[] columns = {"Offer", "Details", "Posted"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        DateTimeFormatter postedDate = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        for (Promotion promotion : promotions.getMonthlyPromotion()) {
            model.addRow(new Object[]{
                promotion.getTitle(),
                promotion.getDescription(),
                promotion.getDatePosted().format(postedDate)
            });
        }

        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        table.getColumnModel().getColumn(1).setPreferredWidth(430);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    // Open the customer screen with a local test account
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            if (DatabaseManager.getInstance().getConnection() == null) {
                javax.swing.JOptionPane.showMessageDialog(
                        null, "Could not connect to the local flight database.");
                return;
            }

            User testUser = new User(1, "john_doe", "", "John", "Doe", "", "Customer");
            JFrame frame = new JFrame("Flight Reservation System - Customer");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new CustomerUI(testUser));
            frame.setSize(1000, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
