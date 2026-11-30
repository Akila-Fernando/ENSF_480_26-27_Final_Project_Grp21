package control;

import entity.Aircraft;
import entity.Flight;
import entity.Reservation;
import entity.Route;
import entity.Seat;
import entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;

public class ReservationDAO {
    private final Connection connection;

    public ReservationDAO() {
        connection = DatabaseManager.getInstance().getConnection();
    }

    public void loadUserReservations(User user){
        ArrayList<Reservation> reservations = new ArrayList<>();

        String sql = """
                        SELECT 
                            r.reservationID, r.status, r.isReturn, r.passengerFirstName, 
                            r.passengerLastName, r.passengerDateOfBirth, 
                            
                            f.flightID, f.flightName, f.departureTime, f.arrivalTime, 
                            f.status AS flightStatus, 
                            
                            rt.routeID, rt.origin, rt.destination, rt.distance, 
                            
                            a.aircraftID, a.model AS aircraftModel, a.capacity AS aircraftCapacity, 
                            a.haulType, 
                            
                            s1.seatID AS departureSeatID, s1.seatNumber AS departureSeatNumber, 
                            s1.class AS departureSeatClass, s1.price AS departureSeatPrice, 
                            s2.seatID AS returnSeatID, s2.seatNumber AS returnSeatNumber, 
                            s2.class AS returnSeatClass, s2.price AS returnSeatPrice
                        FROM Reservation r
                        JOIN Flight f ON r.flightID = f.flightID
                        JOIN Route rt ON f.routeID = rt.routeID
                        JOIN Aircraft a ON f.aircraftID = a.aircraftID
                        LEFT JOIN Seat s1 ON r.departureSeatID = s1.seatID
                        LEFT JOIN Seat s2 ON r.returnSeatID = s2.seatID
                        WHERE r.userID = ? AND r.status = 'Approved'
                        ORDER BY r.dateBooked DESC
                    """;

        if (connection == null) {
            System.err.println("Could not load reservations because the database connection is unavailable.");
            return;
        }
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, user.getUserID());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    // Build the route, aircraft, and flight
                    Route route = new Route(rs.getInt("routeID"), rs.getString("origin"),
                            rs.getString("destination"), rs.getDouble("distance"), "Active");

                    Aircraft aircraft = new Aircraft(rs.getInt("aircraftID"), rs.getString("aircraftModel"), 
                        rs.getInt("aircraftCapacity"), rs.getString("haulType"));

                    Flight flight = new Flight(rs.getInt("flightID"), rs.getString("flightName"), route, aircraft, 
                        rs.getTimestamp("departureTime").toLocalDateTime(), 
                        rs.getTimestamp("arrivalTime").toLocalDateTime(), 
                        rs.getString("flightStatus"));

                    // Build the reservation
                    boolean isReturn = rs.getBoolean("isReturn");
                    Reservation reservation;

                    if (isReturn) {
                        reservation = new Reservation(user, null, rs.getString("passengerFirstName"),
                                rs.getString("passengerLastName"), rs.getString("passengerDateOfBirth"));
                        reservation.setReturnFlight(flight);
                        reservation.setIsReturn();
                    } else {
                        reservation = new Reservation(user, flight, rs.getString("passengerFirstName"),
                                rs.getString("passengerLastName"), rs.getString("passengerDateOfBirth"));
                    }

                    reservation.setStatus(rs.getString("status"));
                    reservation.setReservationID(rs.getInt("reservationID"));

                    // Departure seat
                    if (rs.getObject("departureSeatID") != null) {
                        Seat seat = new Seat(rs.getInt("departureSeatID"), rs.getString("departureSeatNumber"), 
                            rs.getString("departureSeatClass"), rs.getDouble("departureSeatPrice"), false);
                        reservation.setDepartureSeat(seat);
                    }

                    // Return seat
                    if (rs.getObject("returnSeatID") != null) {
                        Seat seat = new Seat(rs.getInt("returnSeatID"),
                                rs.getString("returnSeatNumber"), rs.getString("returnSeatClass"),
                                rs.getDouble("returnSeatPrice"), false);
                        reservation.setReturnSeat(seat);
                    }

                    reservations.add(reservation);
                }
            }

            user.setReservation(reservations);
    
        } catch (SQLException exception) {
            System.err.println("Error loading user reservations: " + exception.getMessage());
        }
    }

    // Cancel the reservation and free its seat
    public boolean cancelReservation(User user, Reservation reservation) {
        if (connection == null) {
            System.err.println("Could not cancel reservation: database unavailable.");
            return false;
        }

        String sql = """
                UPDATE Reservation r
                LEFT JOIN Seat s ON s.seatID = CASE
                    WHEN r.isReturn = TRUE THEN r.returnSeatID
                    ELSE r.departureSeatID
                END
                SET r.status = 'Canceled', s.isAvailable = TRUE
                WHERE r.reservationID = ?
                AND r.userID = ?
                AND r.status = 'Approved'
                """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, reservation.getReservationId());
            stmt.setInt(2, user.getUserID());

            if (stmt.executeUpdate() == 0) {
                return false;
            }

            reservation.setStatus("Canceled");

            Seat seat = reservation.getIsReturn() ? reservation.getReturnSeat() : reservation.getDepartureSeat();

            if (seat != null) {
                seat.setAvailability(true);
            }

            return true;

        } catch (SQLException exception) {
            System.err.println("Error canceling reservation: " + exception.getMessage());
            return false;
        }
    }

    // Save new reservations
    public void addReservations(Map<Integer, Reservation> reservations)
        throws SQLException {

        String sql = """
                INSERT INTO Reservation
                    (userID, flightID, departureSeatID, passengerFirstName,
                    passengerLastName, passengerDateOfBirth, returnSeatID,
                    checkedIn, status, isReturn)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            for (Reservation res : reservations.values()) {
                
                // Departure reservation
                Seat departureSeat = res.getDepartureSeat();

                stmt.setInt(1, res.getUser().getUserID());
                stmt.setInt(2, res.getDepartureFlight().getFlightID());
                
                if (departureSeat == null) {
                    stmt.setObject(3, null);
                } else {
                    stmt.setInt(3, departureSeat.getSeatId());
                }

                stmt.setString(4, res.getFirstName());
                stmt.setString(5, res.getLastName());
                stmt.setString(6, res.getDateOfBirth());
                stmt.setObject(7, null);
                stmt.setBoolean(8, res.getCheckedIn());
                stmt.setString(9, "Approved");
                stmt.setBoolean(10, false);

                stmt.addBatch();

                // Return reservation
                if ((res.getReturnFlight() != null) && (res.getReturnSeat() != null)) {
                    stmt.setInt(1, res.getUser().getUserID());
                    stmt.setInt(2, res.getReturnFlight().getFlightID());
                    stmt.setObject(3, null);
                    stmt.setString(4, res.getFirstName());
                    stmt.setString(5, res.getLastName());
                    stmt.setString(6, res.getDateOfBirth());
                    stmt.setInt(7, res.getReturnSeat().getSeatId());
                    stmt.setBoolean(8, res.getCheckedIn());
                    stmt.setString(9, "Approved");
                    stmt.setBoolean(10, true);

                    stmt.addBatch();
                }
            }

            stmt.executeBatch();

            // Mark selected seats as taken
            SeatsController seatManager = new SeatsController();
            seatManager.updateSeats(connection, reservations);
        }
    }

}


