package control;

import entity.Route;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RouteDAO  {
    private Connection connection;

    public RouteDAO() {
        connection = DatabaseManager.getInstance().getConnection();
    }

    public ArrayList<Route> getAllRoutes() {
        ArrayList<Route> routes = new ArrayList<>();
        String sql = "SELECT * FROM Route";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Route route = new Route(
                        rs.getInt("routeID"),
                        rs.getString("origin"),
                        rs.getString("destination"),
                        rs.getDouble("distance"),
                        rs.getString("status"));
                routes.add(route);
            }
        } catch (SQLException e) {
            System.out.println("Error getting routes: " + e.getMessage());
        }
        return routes;
    }

    public Route getRouteById(int routeID) {
        String sql = "SELECT * FROM Route WHERE routeID = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, routeID);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Route(
                        rs.getInt("routeID"),
                        rs.getString("origin"),
                        rs.getString("destination"),
                        rs.getDouble("distance"),
                        rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("Error getting route: " + e.getMessage());
        }
        return null;
    }

    public boolean addRoute(Route route) {
        String sql = "INSERT INTO Route (origin, destination, distance, status) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, route.getOrigin());
            stmt.setString(2, route.getDestination());
            stmt.setDouble(3, route.getDistance());
            stmt.setString(4, route.getStatus());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding route: " + e.getMessage());
            return false;
        }
    }

    public boolean updateRoute(Route route) {
        String sql = "UPDATE Route SET origin = ?, destination = ?, distance = ?, status = ? WHERE routeID = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, route.getOrigin());
            stmt.setString(2, route.getDestination());
            stmt.setDouble(3, route.getDistance());
            stmt.setString(4, route.getStatus());
            stmt.setInt(5, route.getRouteID());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating route: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteRoute(int routeID) {
        String sql = "DELETE FROM Route WHERE routeID = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, routeID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting route: " + e.getMessage());
            return false;
        }
    }
}
