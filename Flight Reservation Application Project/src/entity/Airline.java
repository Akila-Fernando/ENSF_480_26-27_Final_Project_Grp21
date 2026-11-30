package entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Airline {
    private static Airline airline;
    private final String name;
    private final String airlineCode;
    private List<Flight> flights;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private Airline(String code, String name) {
        this.airlineCode = code;
        this.name = name;
        flights = new ArrayList<>();
    }

    public static Airline getInstance() {
        if (airline == null) {
            airline = new Airline("WS", "WestJet");
        }

        return airline;
    }

    // Setter
    public void setFlights(List<Flight> flights) {this.flights = flights;}


    // Getters
    public List<Flight> getFlights() {return flights;}
    public String getAirlineCode() {return airlineCode;}
    public String getAirlineName() {return name;}

    // Find flights by route and optional departure date
    public List<Flight> searchFlights(String origin, String destination, String date) {
        List<Flight> matches = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (Flight flight : flights) {
            Route route = flight.getRoute();

            if (route != null && flight.getDepartureTime() != null
                    && origin.equalsIgnoreCase(route.getOrigin())
                    && destination.equalsIgnoreCase(route.getDestination())) {
                LocalDate flightDate = flight.getDepartureTime().toLocalDate();
                boolean dateMatches = date.isEmpty()
                        ? !flightDate.isBefore(today)
                        : date.equals(flightDate.format(formatter));

                if (dateMatches) {
                    matches.add(flight);
                }
            }
        }

        return matches;
    }
}