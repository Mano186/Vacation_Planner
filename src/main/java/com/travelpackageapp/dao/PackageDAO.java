package com.travelpackageapp.dao;

import com.travelpackageapp.models.Package;
import com.travelpackageapp.utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PackageDAO {
    public void savePackage(Package pkg) {
        String sql = "INSERT INTO Package (name, destination, activities, description) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, pkg.getName());
            statement.setString(2, pkg.getDestination());
            statement.setString(3, pkg.getActivities());
            statement.setString(4, pkg.getDescription());
            statement.executeUpdate();
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                throw new IllegalArgumentException("A package with this name already exists.", e);
            }
            throw new IllegalStateException("Unable to save the travel package.", e);
        }
    }

    public List<Package> getAllPackages() {
        List<Package> packages = new ArrayList<>();
        String sql = "SELECT * FROM Package";
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                int packageId = resultSet.getInt("package_id");
                String name = resultSet.getString("name");
                String destination = resultSet.getString("destination");
                String activities = resultSet.getString("activities");
                String description = resultSet.getString("description");
                Package pkg = new Package(packageId, name, destination, activities, description);
                packages.add(pkg);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Unable to load travel packages.", e);
        }
        return packages;
    }
}
