package entity;

import java.time.LocalDateTime;

public class Flight {
    private int flightID;
    private String flightName;
    private Route route;
    private Aircraft aircraft;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status;

    public Flight(int flightID, String flightName, Route route, Aircraft aircraft,
                  LocalDateTime departureTime, LocalDateTime arrivalTime, String status) {
        this.flightID = flightID;
        this.flightName = flightName;
        this.route = route;
        this.aircraft = aircraft;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = status;
    }

    // getters
    public int getFlightID() { return flightID; }
    public String getFlightName() { return flightName; }
    public Route getRoute() { return route; }
    public Aircraft getAircraft() { return aircraft; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public String getStatus() { return status; }

    // setters
    public void setFlightID(int flightID) { this.flightID = flightID; }
    public void setFlightName(String flightName) { this.flightName = flightName; }
    public void setRoute(Route route) { this.route = route; }
    public void setAircraft(Aircraft aircraft) { this.aircraft = aircraft; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return flightName + " (" + route + ")";
    }
}
