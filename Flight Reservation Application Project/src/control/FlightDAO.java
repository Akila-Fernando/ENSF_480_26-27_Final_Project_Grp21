package control;

import entity.Aircraft;
import entity.Flight;
import entity.Route;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class FlightDAO {
    private Connection connection;
    private RouteDAO routeDAO;
    private AircraftDAO aircraftDAO;

    public FlightDAO() {
        connection = DatabaseManager.getInstance().getConnection();
        routeDAO = new RouteDAO();
        aircraftDAO = new AircraftDAO();
    }

    public ArrayList<Flight> getAllFlights() {
        ArrayList<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM Flight ORDER BY departureTime";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                // the table only stores IDs, so look up the full Route and Aircraft
                Route route = routeDAO.getRouteById(rs.getInt("routeID"));
                Aircraft aircraft = aircraftDAO.getAircraftById(rs.getInt("aircraftID"));

                Flight flight = new Flight(
                        rs.getInt("flightID"),
                        rs.getString("flightName"),
                        route,
                        aircraft,
                        rs.getTimestamp("departureTime").toLocalDateTime(),
                        rs.getTimestamp("arrivalTime").toLocalDateTime(),
                        rs.getString("status"));
                flights.add(flight);
            }
        } catch (SQLException e) {
            System.out.println("Error getting flights: " + e.getMessage());
        }
        return flights;
    }

    public boolean addFlight(Flight flight) {
        String sql = "INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, flight.getFlightName());
            stmt.setInt(2, flight.getRoute().getRouteID());
            stmt.setInt(3, flight.getAircraft().getAircraftID());
            stmt.setTimestamp(4, Timestamp.valueOf(flight.getDepartureTime()));
            stmt.setTimestamp(5, Timestamp.valueOf(flight.getArrivalTime()));
            stmt.setString(6, flight.getStatus());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding flight: " + e.getMessage());
            return false;
        }
    }

    public boolean updateFlight(Flight flight) {
        String sql = "UPDATE Flight SET flightName = ?, routeID = ?, aircraftID = ?, departureTime = ?, "
                + "arrivalTime = ?, status = ? WHERE flightID = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, flight.getFlightName());
            stmt.setInt(2, flight.getRoute().getRouteID());
            stmt.setInt(3, flight.getAircraft().getAircraftID());
            stmt.setTimestamp(4, Timestamp.valueOf(flight.getDepartureTime()));
            stmt.setTimestamp(5, Timestamp.valueOf(flight.getArrivalTime()));
            stmt.setString(6, flight.getStatus());
            stmt.setInt(7, flight.getFlightID());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating flight: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteFlight(int flightID) {
        String sql = "DELETE FROM Flight WHERE flightID = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, flightID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting flight: " + e.getMessage());
            return false;
        }
    }
}
