package com.travelpackageapp.controllers;

import com.travelpackageapp.dao.UserDAO;
import com.travelpackageapp.models.User;
import com.travelpackageapp.views.DashboardView;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class LoginController {
    private final UserDAO userDAO = new UserDAO();
    private final Stage primaryStage;
    private final Runnable onBack;

    public LoginController(Stage primaryStage, Runnable onBack) {
        this.primaryStage = primaryStage;
        this.onBack = onBack;
    }

    public void handleLoginButtonClick(String username, String password, Label feedback) {
        String normalizedUsername = username == null ? "" : username.trim();
        if (normalizedUsername.isEmpty() || password == null || password.isEmpty()) {
            feedback.setText("Enter both your username and password.");
            return;
        }

        try {
            User user = userDAO.getUserByUsername(normalizedUsername);
            if (user == null || !user.getPassword().equals(password)) {
                feedback.setText("That username and password do not match.");
                return;
            }

            DashboardView dashboardView = new DashboardView(normalizedUsername);
            dashboardView.getView(primaryStage);
        } catch (IllegalStateException e) {
            System.err.println("Unable to log in: " + e.getMessage());
            feedback.setText("Unable to connect to the account service. Please try again.");
        }
    }

    public void goBack() {
        onBack.run();
    }
}
