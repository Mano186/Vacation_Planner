package com.travelpackageapp.controllers;

import com.travelpackageapp.dao.AdminLoginDAO;
import com.travelpackageapp.dao.PackageDAO;
import com.travelpackageapp.views.AddPackageView;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AdminLoginController {
    private final AdminLoginDAO adminLoginDAO = new AdminLoginDAO();
    private final PackageDAO packageDAO = new PackageDAO();

    public boolean handleAdminLogin(String username, String password) {
        return adminLoginDAO.login(username, password);
    }

    public void showAddPackageDialog(Stage primaryStage, Runnable onPackageAdded) {
        Stage stage = new Stage();
        stage.initOwner(primaryStage);
        stage.initModality(Modality.WINDOW_MODAL);
        stage.setTitle("Add travel package");

        AddPackageView addPackageView = new AddPackageView(this, stage, onPackageAdded);
        Scene addPackageScene = new Scene(addPackageView.getView(), 520, 600);
        com.travelpackageapp.views.AppStyles.apply(addPackageScene);
        stage.setScene(addPackageScene);
        stage.setMinWidth(480);
        stage.setMinHeight(540);
        stage.show();
        stage.centerOnScreen();
    }

    public void handlePackageAddition(
            com.travelpackageapp.models.Package pkg,
            Stage dialogStage,
            Runnable onPackageAdded,
            Label feedback) {
        try {
            packageDAO.savePackage(pkg);
        } catch (IllegalArgumentException e) {
            feedback.setText(e.getMessage());
            return;
        } catch (IllegalStateException e) {
            System.err.println("Unable to add package: " + e.getMessage());
            feedback.setText("Could not save the package. Check the database connection and try again.");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(dialogStage.getOwner());
        alert.setTitle("Success");
        alert.setHeaderText("Package added");
        alert.setContentText("The travel package was saved successfully.");
        alert.showAndWait();

        dialogStage.close();
        onPackageAdded.run();
    }
}
