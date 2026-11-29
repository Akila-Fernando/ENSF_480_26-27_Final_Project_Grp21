package control;

import entity.Aircraft;
import entity.Flight;
import entity.Route;

import java.util.ArrayList;

public class AdminController {
    private FlightDAO flightDAO;
    private RouteDAO routeDAO;
    private AircraftDAO aircraftDAO;

    public AdminController() {
        flightDAO = new FlightDAO();
        routeDAO = new RouteDAO();
        aircraftDAO = new AircraftDAO();
    }

    // Each add/update/delete method returns null if it worked,
    // or an error message the screen can show to the admin.

    // ---------- Flights ----------

    public ArrayList<Flight> getAllFlights() {
        return flightDAO.getAllFlights();
    }

    public String addFlight(Flight flight) {
        String error = checkFlight(flight);
        if (error != null) {
            return error;
        }
        if (!flightDAO.addFlight(flight)) {
            return "Could not add flight.";
        }
        return null;
    }

    public String updateFlight(Flight flight) {
        String error = checkFlight(flight);
        if (error != null) {
            return error;
        }
        if (!flightDAO.updateFlight(flight)) {
            return "Could not update flight.";
        }
        return null;
    }

    public String deleteFlight(int flightID) {
        if (!flightDAO.deleteFlight(flightID)) {
            return "Could not delete flight. It may have reservations.";
        }
        return null;
    }

    private String checkFlight(Flight flight) {
        if (flight.getFlightName() == null || flight.getFlightName().trim().isEmpty()) {
            return "Flight name is required.";
        }
        if (flight.getRoute() == null) {
            return "Please choose a route.";
        }
        if (flight.getAircraft() == null) {
            return "Please choose an aircraft.";
        }
        if (flight.getDepartureTime() == null || flight.getArrivalTime() == null) {
            return "Departure and arrival times are required.";
        }
        if (!flight.getArrivalTime().isAfter(flight.getDepartureTime())) {
            return "Arrival time must be after departure time.";
        }
        return null;
    }

    // ---------- Routes ----------

    public ArrayList<Route> getAllRoutes() {
        return routeDAO.getAllRoutes();
    }

    public String addRoute(Route route) {
        String error = checkRoute(route);
        if (error != null) {
            return error;
        }
        if (!routeDAO.addRoute(route)) {
            return "Could not add route.";
        }
        return null;
    }

    public String updateRoute(Route route) {
        String error = checkRoute(route);
        if (error != null) {
            return error;
        }
        if (!routeDAO.updateRoute(route)) {
            return "Could not update route.";
        }
        return null;
    }

    public String deleteRoute(int routeID) {
        // don't leave flights without a route
        for (Flight flight : flightDAO.getAllFlights()) {
            if (flight.getRoute() != null && flight.getRoute().getRouteID() == routeID) {
                return "This route is used by flight " + flight.getFlightName() + ". Delete or change that flight first.";
            }
        }
        if (!routeDAO.deleteRoute(routeID)) {
            return "Could not delete route.";
        }
        return null;
    }

    private String checkRoute(Route route) {
        if (route.getOrigin() == null || route.getOrigin().trim().isEmpty()) {
            return "Origin is required.";
        }
        if (route.getDestination() == null || route.getDestination().trim().isEmpty()) {
            return "Destination is required.";
        }
        if (route.getOrigin().trim().equalsIgnoreCase(route.getDestination().trim())) {
            return "Origin and destination must be different.";
        }
        if (route.getDistance() <= 0) {
            return "Distance must be greater than 0.";
        }
        return null;
    }

    // ---------- Aircraft ----------

    public ArrayList<Aircraft> getAllAircraft() {
        return aircraftDAO.getAllAircraft();
    }

    public String addAircraft(Aircraft aircraft) {
        String error = checkAircraft(aircraft);
        if (error != null) {
            return error;
        }
        if (!aircraftDAO.addAircraft(aircraft)) {
            return "Could not add aircraft.";
        }
        return null;
    }

    public String updateAircraft(Aircraft aircraft) {
        String error = checkAircraft(aircraft);
        if (error != null) {
            return error;
        }
        if (!aircraftDAO.updateAircraft(aircraft)) {
            return "Could not update aircraft.";
        }
        return null;
    }

    public String deleteAircraft(int aircraftID) {
        // don't leave flights without an aircraft
        for (Flight flight : flightDAO.getAllFlights()) {
            if (flight.getAircraft() != null && flight.getAircraft().getAircraftID() == aircraftID) {
                return "This aircraft is used by flight " + flight.getFlightName() + ". Delete or change that flight first.";
            }
        }
        if (!aircraftDAO.deleteAircraft(aircraftID)) {
            return "Could not delete aircraft.";
        }
        return null;
    }

    private String checkAircraft(Aircraft aircraft) {
        if (aircraft.getModel() == null || aircraft.getModel().trim().isEmpty()) {
            return "Model is required.";
        }
        if (aircraft.getCapacity() <= 0) {
            return "Capacity must be greater than 0.";
        }
        return null;
    }
}
