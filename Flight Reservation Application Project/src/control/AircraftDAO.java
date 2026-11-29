package control;

import entity.Aircraft;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AircraftDAO {
    private Connection connection;

    public AircraftDAO() {
        connection = DatabaseManager.getInstance().getConnection();
    }

    public ArrayList<Aircraft> getAllAircraft() {
        ArrayList<Aircraft> aircraftList = new ArrayList<>();
        String sql = "SELECT * FROM Aircraft";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Aircraft aircraft = new Aircraft(
                        rs.getInt("aircraftID"),
                        rs.getString("model"),
                        rs.getInt("capacity"),
                        rs.getString("haulType"));
                aircraftList.add(aircraft);
            }
        } catch (SQLException e) {
            System.out.println("Error getting aircraft: " + e.getMessage());
        }
        return aircraftList;
    }

    public Aircraft getAircraftById(int aircraftID) {
        String sql = "SELECT * FROM Aircraft WHERE aircraftID = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, aircraftID);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Aircraft(
                        rs.getInt("aircraftID"),
                        rs.getString("model"),
                        rs.getInt("capacity"),
                        rs.getString("haulType"));
            }
        } catch (SQLException e) {
            System.out.println("Error getting aircraft: " + e.getMessage());
        }
        return null;
    }

    public boolean addAircraft(Aircraft aircraft) {
        String sql = "INSERT INTO Aircraft (model, capacity, haulType) VALUES (?, ?, ?)";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, aircraft.getModel());
            stmt.setInt(2, aircraft.getCapacity());
            stmt.setString(3, aircraft.getHaulType());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding aircraft: " + e.getMessage());
            return false;
        }
    }

    public boolean updateAircraft(Aircraft aircraft) {
        String sql = "UPDATE Aircraft SET model = ?, capacity = ?, haulType = ? WHERE aircraftID = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, aircraft.getModel());
            stmt.setInt(2, aircraft.getCapacity());
            stmt.setString(3, aircraft.getHaulType());
            stmt.setInt(4, aircraft.getAircraftID());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating aircraft: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteAircraft(int aircraftID) {
        String sql = "DELETE FROM Aircraft WHERE aircraftID = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, aircraftID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting aircraft: " + e.getMessage());
            return false;
        }
    }
}
