package com.travelpackageapp.views;

import com.travelpackageapp.dao.PackageDAO;
import com.travelpackageapp.models.Package;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PackagesView {
    public VBox getView(Stage primaryStage) {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(24));

        Label title = new Label("Available Packages");
        title.getStyleClass().add("section-title");

        VBox packageList = new VBox(12);
        packageList.setAlignment(Pos.TOP_LEFT);
        PackageDAO packageDAO = new PackageDAO();
        refreshPackageList(packageList, packageDAO, primaryStage);

        ScrollPane packageScrollPane = new ScrollPane(packageList);
        packageScrollPane.setFitToWidth(true);
        packageScrollPane.setPrefViewportHeight(420);
        packageScrollPane.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(packageScrollPane, javafx.scene.layout.Priority.ALWAYS);

        Button addPackageButton = new Button("Add package");
        addPackageButton.getStyleClass().add("button-primary");
        addPackageButton.setOnAction(event ->
                new AdminLoginView().showAdminLoginDialog(
                        primaryStage,
                        () -> refreshPackageList(packageList, packageDAO, primaryStage)));

        root.getChildren().addAll(title, packageScrollPane, addPackageButton);
        return root;
    }

    private void refreshPackageList(VBox packageList, PackageDAO packageDAO, Stage primaryStage) {
        packageList.getChildren().clear();
        for (Package packageInfo : packageDAO.getAllPackages()) {
            Label packageName = new Label(packageInfo.getName());
            packageName.getStyleClass().add("feature-title");

            Label destination = new Label("Destination: " + packageInfo.getDestination());
            Label activities = new Label(packageInfo.getActivities().isBlank()
                    ? "Activities: to be announced"
                    : "Activities: " + packageInfo.getActivities());
            Label description = new Label(packageInfo.getDescription().isBlank()
                    ? "More trip details coming soon."
                    : packageInfo.getDescription());
            description.setWrapText(true);

            Button bookButton = new Button("Book package");
            bookButton.getStyleClass().add("button-primary");
            bookButton.setOnAction(event -> BookingFormView.showBookingForm(packageInfo, primaryStage));

            VBox card = new VBox(10, packageName, destination, activities, description, bookButton);
            card.setPadding(new Insets(18));
            card.setMaxWidth(Double.MAX_VALUE);
            card.getStyleClass().add("feature-card");
            packageList.getChildren().add(card);
        }

        if (packageList.getChildren().isEmpty()) {
            Label emptyState = new Label("No travel packages yet. An administrator can add the first one.");
            emptyState.getStyleClass().add("feature-description");
            packageList.getChildren().add(emptyState);
        }
    }
}
