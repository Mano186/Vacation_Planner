package com.travelpackageapp.views;

import com.travelpackageapp.controllers.SignupController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

import java.util.function.Consumer;

public class SignupView {
    private final SignupController controller = new SignupController();
    private final Consumer<String> onRegistered;
    private final Runnable onBack;
    private final Runnable onLogin;

    public SignupView(Consumer<String> onRegistered, Runnable onBack, Runnable onLogin) {
        this.onRegistered = onRegistered;
        this.onBack = onBack;
        this.onLogin = onLogin;
    }

    public BorderPane getView() {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("auth-root");

        Label brand = new Label("VacationBook");
        brand.getStyleClass().add("brand");
        Button backButton = new Button("← Home");
        backButton.getStyleClass().add("button-text");
        backButton.setOnAction(event -> onBack.run());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox header = new HBox(brand, spacer, backButton);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(16, 36, 16, 36));
        root.setTop(header);

        Label title = new Label("Start planning");
        title.getStyleClass().add("auth-title");
        Label subtitle = new Label("Create an account to keep your travel plans together.");
        subtitle.getStyleClass().add("auth-subtitle");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Choose a username");
        usernameField.setMaxWidth(Double.MAX_VALUE);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password (at least 8 characters)");
        passwordField.setMaxWidth(Double.MAX_VALUE);

        Label feedback = new Label();
        feedback.getStyleClass().add("form-message");
        feedback.setWrapText(true);

        Button signupButton = new Button("Create account");
        signupButton.getStyleClass().add("button-primary");
        signupButton.setMaxWidth(Double.MAX_VALUE);
        signupButton.setOnAction(event -> controller.handleSignupButtonClick(
                usernameField.getText(), passwordField.getText(), feedback, onRegistered));
        passwordField.setOnAction(event -> controller.handleSignupButtonClick(
                usernameField.getText(), passwordField.getText(), feedback, onRegistered));

        Button loginButton = new Button("I already have an account");
        loginButton.getStyleClass().add("button-text");
        loginButton.setOnAction(event -> onLogin.run());

        VBox form = new VBox(16, title, subtitle, usernameField, passwordField, feedback, signupButton, loginButton);
        form.setAlignment(Pos.CENTER_LEFT);
        form.setMaxWidth(440);
        form.setPadding(new Insets(36));
        form.getStyleClass().add("auth-card");

        StackPane center = new StackPane(form);
        center.setPadding(new Insets(30));
        root.setCenter(center);
        return root;
    }
}
