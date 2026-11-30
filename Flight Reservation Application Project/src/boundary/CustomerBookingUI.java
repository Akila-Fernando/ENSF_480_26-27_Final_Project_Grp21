package boundary;

import boundary.utility.DateValidator;
import control.BookingController;
import control.CreditCardPayment;
import control.PayPalPayment;
import control.PaymentStrategy;
import control.FlightController;
import control.RouteController;
import control.SeatsController;
import entity.Airline;
import entity.Flight;
import entity.Reservation;
import entity.Seat;
import entity.User;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

@SuppressWarnings("serial")
public class CustomerBookingUI extends JPanel {
    private static final DateTimeFormatter FLIGHT_TIME =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private Flight selectedFlight;
    private Seat selectedSeat;
    private Flight selectedReturnFlight;
    private Seat selectedReturnSeat;
    private boolean roundTripSearch;

    private record FlightOption(Flight flight, boolean returnLeg) {}

    public CustomerBookingUI(User user) {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        RouteController routes = new RouteController();
        JComboBox<String> from = new JComboBox<>(routes.getOrigins());
        JComboBox<String> to = new JComboBox<>(routes.getDestinations());
        JComboBox<String> tripType = new JComboBox<>(new String[]{"One-way", "Round Trip"});
        JTextField dateField = new JTextField();
        JTextField returnDateField = new JTextField();
        dateField.setToolTipText("DD-MM-YYYY, or leave blank");
        returnDateField.setToolTipText("DD-MM-YYYY, or leave blank");
        returnDateField.setEnabled(false);
        JButton searchButton = new JButton("Search Flights");
        JLabel status = new JLabel("Choose a route. Leave dates blank to see upcoming flights.");

        JPanel form = new JPanel(new GridLayout(2, 3, 12, 8));
        form.add(searchField("Trip type", tripType));
        form.add(searchField("From", from));
        form.add(searchField("To", to));
        form.add(searchField("Departure date (optional)", dateField));
        form.add(searchField("Return date (optional)", returnDateField));

        JPanel searchAction = new JPanel(new BorderLayout());
        searchAction.add(searchButton, BorderLayout.SOUTH);
        form.add(searchAction);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        ImageIcon banner = new ImageIcon("images/customer-banner.jpg");
        if (banner.getIconWidth() > 0 && banner.getIconHeight() > 0) {
            top.add(createBanner(banner), BorderLayout.NORTH);
        }
        top.add(form, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        String[] columns = {"Leg", "Flight", "Departure", "Arrival", "Status"};
        DefaultTableModel results = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(results);
        table.setRowHeight(26);
        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);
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
        add(bottom, BorderLayout.SOUTH);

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

            if (!date.isEmpty() && !DateValidator.validateDate(date)) {
                status.setText("Use DD-MM-YYYY for a departure date today or later.");
                return;
            }

            String returnDate = returnDateField.getText().trim();
            if (roundTripSearch) {
                if (!returnDate.isEmpty() && !DateValidator.validateDate(returnDate)) {
                    status.setText("Use DD-MM-YYYY for a return date today or later.");
                    return;
                }

                DateTimeFormatter inputDate = DateTimeFormatter.ofPattern("dd-MM-uuuu");
                if (!date.isEmpty() && !returnDate.isEmpty()
                        && LocalDate.parse(returnDate, inputDate).isBefore(LocalDate.parse(date, inputDate))) {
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

    }

    private JPanel searchField(String text, JComponent input) {
        JPanel field = new JPanel(new BorderLayout(0, 3));
        JLabel label = new JLabel(text);
        label.setLabelFor(input);
        field.add(label, BorderLayout.NORTH);
        field.add(input, BorderLayout.CENTER);
        return field;
    }

    // Crop the photo to fit the banner without stretching it
    private JPanel createBanner(ImageIcon banner) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);

                double scale = Math.max((double) getWidth() / banner.getIconWidth(),
                        (double) getHeight() / banner.getIconHeight());
                int width = (int) Math.ceil(banner.getIconWidth() * scale);
                int height = (int) Math.ceil(banner.getIconHeight() * scale);

                Graphics2D imageGraphics = (Graphics2D) graphics.create();
                imageGraphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                imageGraphics.drawImage(banner.getImage(), (getWidth() - width) / 2,
                        (getHeight() - height) / 2, width, height, this);
                imageGraphics.dispose();
            }
        };

        panel.setPreferredSize(new Dimension(0, 150));
        return panel;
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
}
