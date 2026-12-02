package com.travelpackageapp.views;

import com.travelpackageapp.controllers.AdminLoginController;
import com.travelpackageapp.models.Package;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AddPackageView {
    private final AdminLoginController adminLoginController;
    private final Stage dialogStage;
    private final Runnable onPackageAdded;

    public AddPackageView(
            AdminLoginController adminLoginController,
            Stage dialogStage,
            Runnable onPackageAdded) {
        this.adminLoginController = adminLoginController;
        this.dialogStage = dialogStage;
        this.onPackageAdded = onPackageAdded;
    }

    public VBox getView() {
        Label title = new Label("Add travel package");
        title.getStyleClass().add("auth-title");

        Label subtitle = new Label("Add the trip details visitors will see.");
        subtitle.getStyleClass().add("auth-subtitle");

        TextField nameField = new TextField();
        nameField.setPromptText("Package name");

        TextField destinationField = new TextField();
        destinationField.setPromptText("Destination");

        TextField activitiesField = new TextField();
        activitiesField.setPromptText("Activities (optional)");

        TextArea descriptionField = new TextArea();
        descriptionField.setPromptText("Description (optional)");
        descriptionField.setWrapText(true);
        descriptionField.setPrefRowCount(4);
        descriptionField.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(descriptionField, Priority.SOMETIMES);

        Label feedback = new Label();
        feedback.getStyleClass().add("form-message");
        feedback.setWrapText(true);

        Button addButton = new Button("Add package");
        addButton.getStyleClass().add("button-primary");
        addButton.setDefaultButton(true);
        addButton.setOnAction(event -> {
            String name = nameField.getText() == null ? "" : nameField.getText().trim();
            String destination = destinationField.getText() == null ? "" : destinationField.getText().trim();
            if (name.isEmpty() || destination.isEmpty()) {
                feedback.setText("Package name and destination are required.");
                return;
            }

            Package pkg = new Package(
                    name,
                    destination,
                    activitiesField.getText() == null ? "" : activitiesField.getText().trim(),
                    descriptionField.getText() == null ? "" : descriptionField.getText().trim());
            adminLoginController.handlePackageAddition(pkg, dialogStage, onPackageAdded, feedback);
        });

        Button backButton = new Button("Back");
        backButton.getStyleClass().add("button-secondary");
        backButton.setCancelButton(true);
        backButton.setOnAction(event -> dialogStage.close());

        HBox actions = new HBox(12, backButton, addButton);
        actions.setAlignment(Pos.CENTER_RIGHT);

        VBox form = new VBox(16, title, subtitle, nameField, destinationField, activitiesField,
                descriptionField, feedback, actions);
        form.setAlignment(Pos.CENTER_LEFT);
        form.setPadding(new Insets(30));
        form.getStyleClass().add("dialog-card");

        VBox root = new VBox(form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24));
        root.getStyleClass().add("dialog-root");
        return root;
    }
}
