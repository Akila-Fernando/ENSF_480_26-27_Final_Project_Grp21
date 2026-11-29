package control;

import entity.Route;

import java.util.ArrayList;

public class RouteController {
    private final RouteDAO routeDAO;

    public RouteController() {
        routeDAO = new RouteDAO();
    }

    // Get the cities customers can fly from
    public String[] getOrigins() {
        return getRouteOptions(true);
    }

    // Get the cities customers can fly to
    public String[] getDestinations() {
        return getRouteOptions(false);
    }

    private String[] getRouteOptions(boolean useOrigin) {
        ArrayList<String> cities = new ArrayList<>();

        if (DatabaseManager.getInstance().getConnection() == null) {
            return new String[0];
        }

        for (Route route : routeDAO.getAllRoutes()) {
            if (!"Active".equalsIgnoreCase(route.getStatus())) {
                continue;
            }

            String city = useOrigin ? route.getOrigin() : route.getDestination();

            if (city != null && !cities.contains(city)) {
                cities.add(city);
            }
        }

        return cities.toArray(new String[0]);
    }
}