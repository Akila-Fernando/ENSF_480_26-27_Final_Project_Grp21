package entity;

public class Route {
    private int routeID;
    private String origin;
    private String destination;
    private double distance;
    private String status;

    public Route(int routeID, String origin, String destination, double distance, String status) {
        this.routeID = routeID;
        this.origin = origin;
        this.destination = destination;
        this.distance = distance;
        this.status = status;
    }

    // getters
    public int getRouteID() { return routeID; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public double getDistance() { return distance; }
    public String getStatus() { return status; }

    // setters
    public void setRouteID(int routeID) { this.routeID = routeID; }
    public void setOrigin(String origin) { this.origin = origin; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setDistance(double distance) { this.distance = distance; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return origin + " -> " + destination;
    }
}
