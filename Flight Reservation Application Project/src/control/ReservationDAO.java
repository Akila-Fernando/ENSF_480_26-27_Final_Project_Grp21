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
import java.util.List;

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


    // Agent operations use the same connection as customer booking.
    private final FlightDAO flightDAO = new FlightDAO();

    private void setSeatAvailable(int seatId) throws SQLException {
        try (PreparedStatement stmt = connection.prepareStatement("UPDATE Seat SET isAvailable = TRUE WHERE seatID = ?")) {
            stmt.setInt(1, seatId);
            stmt.executeUpdate();
        }
    }

    public boolean cancelReservation(Reservation res) {
        try { modifyReservation(res, res.getFirstName(), res.getLastName(), res.getDateOfBirth(), "Canceled", null); return true; }
        catch (SQLException e) { return false; }
    }

	public List<Reservation> getAllReservations() {
		List<Reservation> reservations = new ArrayList<>();
        Map<Integer, Flight> flights = new java.util.HashMap<>();
        for (Flight f : flightDAO.getAllFlights()) flights.put(f.getFlightID(), f);

		String sql = """
				    SELECT
				        r.reservationID,
				        r.isReturn,
				        r.checkedIn,
				        r.status,
				        r.dateBooked,
				        r.flightID,
				        r.passengerFirstName,
				        r.passengerLastName,
				        r.passengerDateOfBirth,

				        u.userID, u.firstName AS bookerFirstName, u.lastName AS bookerLastName, u.username,

				        f.flightID, f.flightName, f.departureTime, f.arrivalTime,

				        s1.seatID AS departureSeatID, s1.seatNumber AS departureSeatNumber,
				  s1.class AS departureSeatClass, s1.price AS departureSeatPrice,

				  s2.seatID AS returnSeatID, s2.seatNumber AS returnSeatNumber,
				  s2.class AS returnSeatClass, s2.price AS returnSeatPrice

				    FROM Reservation r
				    JOIN User u ON r.userID = u.userID
				    JOIN Flight f ON r.flightID = f.flightID
				    LEFT JOIN Seat s1 ON r.departureSeatID = s1.seatID
				    LEFT JOIN Seat s2 ON r.returnSeatID = s2.seatID
				    ORDER BY r.dateBooked DESC
				""";

		try (PreparedStatement stmt = connection.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {

				// Booker
				User booker = new User(rs.getInt("userID"), rs.getString("username"), null,
						rs.getString("bookerFirstName"), rs.getString("bookerLastName"), null, "CUSTOMER");

				// Flight
				Flight flight = flights.get(rs.getInt("flightID"));

				// Reservation object
				Reservation reservation = new Reservation(booker, flight, rs.getString("passengerFirstName"),
						rs.getString("passengerLastName"), rs.getString("passengerDateOfBirth"));

				// Seats
				// --- Departure seat ---
				if (rs.getObject("departureSeatID") != null) {
					Seat seat = new Seat(rs.getInt("departureSeatID"), rs.getString("departureSeatNumber"),
							rs.getString("departureSeatClass"), rs.getDouble("departureSeatPrice"), false);
					reservation.setDepartureSeat(seat);
				}

				// --- Return seat ---
				if (rs.getObject("returnSeatID") != null) {
					Seat seat = new Seat(rs.getInt("returnSeatID"), rs.getString("returnSeatNumber"),
							rs.getString("returnSeatClass"), rs.getDouble("returnSeatPrice"), false);
					reservation.setReturnSeat(seat);
				}

				// Metadata
				reservation.setReservationID(rs.getInt("reservationID"));
				reservation.setStatus(rs.getString("status"));

				reservation.setDateBooked(rs.getTimestamp("dateBooked").toLocalDateTime());

				if (rs.getBoolean("isReturn")) {
					reservation.setIsReturn();
					reservation.setReturnFlight(flight);
					reservation.setDepartureFlight(null);
				}

				if (rs.getBoolean("checkedIn")) {
					reservation.setCheckedIn();
				}

				reservations.add(reservation);
			}

		} catch (SQLException e) {
			throw new IllegalStateException("Could not load reservations", e);
		}

		return reservations;
	}

    public void modifyReservation(Reservation r, String first, String last, String dob, String status, Seat selected) throws SQLException {
        boolean auto = connection.getAutoCommit();
        if (!auto) throw new SQLException("Another transaction is active.");
        connection.setAutoCommit(false);
        try {
            int flight; Integer old; boolean ret; String previous;
            try (PreparedStatement q = connection.prepareStatement("SELECT flightID,isReturn,departureSeatID,returnSeatID,status FROM Reservation WHERE reservationID=? FOR UPDATE")) {
                q.setInt(1,r.getReservationId());
                try (ResultSet rs=q.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Reservation not found.");
                    flight=rs.getInt("flightID"); ret=rs.getBoolean("isReturn"); previous=rs.getString("status");
                    old=(Integer)rs.getObject(ret?"returnSeatID":"departureSeatID");
                }
            }
            if ("Canceled".equals(previous)) throw new SQLException("Canceled reservations cannot be changed.");
            boolean cancel="Canceled".equals(status);
            Integer next=selected==null?old:Integer.valueOf(selected.getSeatId());
            if (!cancel && !java.util.Objects.equals(old,next)) {
                try (PreparedStatement q=connection.prepareStatement("UPDATE Seat SET isAvailable=FALSE WHERE seatID=? AND isAvailable=TRUE AND EXISTS (SELECT 1 FROM FlightSeat WHERE flightID=? AND seatID=?)")) {
                    q.setInt(1,next);q.setInt(2,flight);q.setInt(3,next);
                    if(q.executeUpdate()!=1) throw new SQLException("Seat is no longer available for this flight.");
                }
            }
            if (old!=null && (cancel || !java.util.Objects.equals(old,next))) setSeatAvailable(old);
            String col=ret?"returnSeatID":"departureSeatID";
            try (PreparedStatement q=connection.prepareStatement("UPDATE Reservation SET passengerFirstName=?,passengerLastName=?,passengerDateOfBirth=?,status=?,"+col+"=? WHERE reservationID=?")) {
                q.setString(1,first);q.setString(2,last);q.setString(3,dob);q.setString(4,status);q.setObject(5,cancel?old:next);q.setInt(6,r.getReservationId());q.executeUpdate();
            }
            connection.commit();
        } catch(SQLException | RuntimeException e) { connection.rollback(); throw e; }
        finally { connection.setAutoCommit(auto); }
    }

	public void cancelAllReservationsForUser(int userId) throws SQLException {

        String findSql = """
            SELECT reservationID, isReturn, departureSeatID, returnSeatID
            FROM Reservation
            WHERE userID = ? AND status <> 'Canceled'
        """;

        String cancelSql = "UPDATE Reservation SET status = 'Canceled' WHERE reservationID = ?";

        connection.setAutoCommit(false);

        try (
            PreparedStatement findStmt = connection.prepareStatement(findSql);
            PreparedStatement cancelStmt = connection.prepareStatement(cancelSql)
        ) {
            findStmt.setInt(1, userId);

            ResultSet rs = findStmt.executeQuery();

            while (rs.next()) {

                int resId = rs.getInt("reservationID");
                boolean isReturn = rs.getBoolean("isReturn");
                Integer depSeat = (Integer) rs.getObject("departureSeatID");
                Integer retSeat = (Integer) rs.getObject("returnSeatID");

                cancelStmt.setInt(1, resId);
                cancelStmt.executeUpdate();

                if (!isReturn && depSeat != null) {
                    setSeatAvailable(depSeat);
                }

                if (isReturn && retSeat != null) {
                    setSeatAvailable(retSeat);
                }
            }

            connection.commit();
            System.out.println("All reservations canceled and seats freed for userID=" + userId);

        } catch (SQLException ex) {
            connection.rollback();
            System.err.println("Rollback: could not cancel reservations for userID=" + userId);
            throw ex;
        } finally {
            connection.setAutoCommit(true);
        }
    } 


}
