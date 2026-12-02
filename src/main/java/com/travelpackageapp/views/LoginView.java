package com.travelpackageapp.views;

import com.travelpackageapp.controllers.LoginController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {
    private final LoginController controller;
    private final String initialUsername;
    private final Runnable onSignup;

    public LoginView(Stage primaryStage, Runnable onBack, String initialUsername, Runnable onSignup) {
        this.controller = new LoginController(primaryStage, onBack);
        this.initialUsername = initialUsername;
        this.onSignup = onSignup;
    }

    public BorderPane getView() {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("auth-root");

        Label brand = new Label("VacationBook");
        brand.getStyleClass().add("brand");
        Button backButton = new Button("← Home");
        backButton.getStyleClass().add("button-text");
        backButton.setOnAction(event -> controller.goBack());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox header = new HBox(brand, spacer, backButton);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(16, 36, 16, 36));
        root.setTop(header);

        Label title = new Label("Welcome back");
        title.getStyleClass().add("auth-title");
        Label subtitle = new Label("Sign in to pick up where your next trip begins.");
        subtitle.getStyleClass().add("auth-subtitle");

        TextField usernameField = new TextField(initialUsername);
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(Double.MAX_VALUE);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(Double.MAX_VALUE);

        Label feedback = new Label();
        feedback.getStyleClass().add("form-message");
        feedback.setWrapText(true);

        Button loginButton = new Button("Log in");
        loginButton.getStyleClass().add("button-primary");
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.setOnAction(event ->
                controller.handleLoginButtonClick(usernameField.getText(), passwordField.getText(), feedback));
        passwordField.setOnAction(event ->
                controller.handleLoginButtonClick(usernameField.getText(), passwordField.getText(), feedback));

        Button signupButton = new Button("Create an account");
        signupButton.getStyleClass().add("button-text");
        signupButton.setOnAction(event -> onSignup.run());

        VBox form = new VBox(16, title, subtitle, usernameField, passwordField, feedback, loginButton, signupButton);
        form.setAlignment(Pos.CENTER_LEFT);
        form.setMaxWidth(400);
        form.setPadding(new Insets(36));
        form.getStyleClass().add("auth-card");

        StackPane center = new StackPane(form);
        center.setPadding(new Insets(30));
        root.setCenter(center);
        return root;
    }
}
