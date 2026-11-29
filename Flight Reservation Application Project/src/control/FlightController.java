package control;

import entity.Airline;
import entity.Flight;

import java.util.List;

public class FlightController {
    private final FlightDAO flightDAO;

    public FlightController() {
        flightDAO = new FlightDAO();
    }

    // Load the flight schedule for customer search
    public void loadAllFlights() {
        List<Flight> flights = flightDAO.getAllFlights();
        Airline.getInstance().setFlights(flights);
    }
}