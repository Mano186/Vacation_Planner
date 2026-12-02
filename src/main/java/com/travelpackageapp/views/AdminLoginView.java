package com.travelpackageapp.views;

import com.travelpackageapp.controllers.AdminLoginController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AdminLoginView {
    private final AdminLoginController adminController = new AdminLoginController();

    public void showAdminLoginDialog(Stage primaryStage) {
        showAdminLoginDialog(primaryStage, () -> { });
    }

    public void showAdminLoginDialog(Stage primaryStage, Runnable onPackageAdded) {
        Stage dialog = new Stage();
        dialog.initOwner(primaryStage);
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.setTitle("Administrator sign in");
        dialog.setResizable(false);

        Label title = new Label("Admin sign in");
        title.getStyleClass().add("auth-title");
        Label subtitle = new Label("Sign in to manage travel packages.");
        subtitle.getStyleClass().add("auth-subtitle");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Admin username");
        usernameField.setMaxWidth(Double.MAX_VALUE);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(Double.MAX_VALUE);

        Label feedback = new Label();
        feedback.getStyleClass().add("form-message");
        feedback.setWrapText(true);

        Button loginButton = new Button("Sign in");
        loginButton.getStyleClass().add("button-primary");
        loginButton.setDefaultButton(true);
        loginButton.setMaxWidth(Double.MAX_VALUE);

        Button cancelButton = new Button("Cancel");
        cancelButton.getStyleClass().add("button-secondary");
        cancelButton.setCancelButton(true);
        cancelButton.setMaxWidth(Double.MAX_VALUE);
        cancelButton.setOnAction(event -> dialog.close());

        loginButton.setOnAction(event -> {
            String username = usernameField.getText() == null ? "" : usernameField.getText().trim();
            String password = passwordField.getText();
            if (username.isEmpty() || password == null || password.isEmpty()) {
                feedback.setText("Enter both your admin username and password.");
                return;
            }

            try {
                if (!adminController.handleAdminLogin(username, password)) {
                    feedback.setText("The admin username or password is incorrect.");
                    passwordField.clear();
                    passwordField.requestFocus();
                    return;
                }
                dialog.close();
                adminController.showAddPackageDialog(primaryStage, onPackageAdded);
            } catch (IllegalStateException e) {
                System.err.println("Unable to sign in as admin: " + e.getMessage());
                feedback.setText("Unable to connect to the account service. Please try again.");
            }
        });

        VBox card = new VBox(16, title, subtitle, usernameField, passwordField, feedback, loginButton, cancelButton);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(30));
        card.getStyleClass().add("dialog-card");

        VBox root = new VBox(card);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(22));
        root.getStyleClass().add("dialog-root");

        Scene scene = new Scene(root, 440, 410);
        AppStyles.apply(scene);
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                dialog.close();
            }
        });

        dialog.setScene(scene);
        dialog.show();
        dialog.centerOnScreen();
        usernameField.requestFocus();
    }
}
