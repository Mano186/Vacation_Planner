package com.travelpackageapp.controllers;

import com.travelpackageapp.dao.UserDAO;
import javafx.scene.control.Label;

import java.util.function.Consumer;

public class SignupController {
    private final UserDAO userDAO = new UserDAO();

    public void handleSignupButtonClick(
            String username,
            String password,
            Label feedback,
            Consumer<String> onRegistered) {
        String normalizedUsername = username == null ? "" : username.trim();
        if (normalizedUsername.length() < 3 || normalizedUsername.length() > 32) {
            feedback.setText("Your username must be between 3 and 32 characters.");
            return;
        }
        if (password == null || password.length() < 8) {
            feedback.setText("Choose a password with at least 8 characters.");
            return;
        }

        try {
            if (!userDAO.addUser(normalizedUsername, password)) {
                feedback.setText("That username may already be in use. Try another one.");
                return;
            }
            onRegistered.accept(normalizedUsername);
        } catch (IllegalStateException e) {
            System.err.println("Unable to create account: " + e.getMessage());
            feedback.setText("Unable to create your account right now. Please try again.");
        }
    }
}
