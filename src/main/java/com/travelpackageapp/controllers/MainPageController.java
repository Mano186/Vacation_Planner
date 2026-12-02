package com.travelpackageapp.controllers;

import com.travelpackageapp.views.AdminLoginView;
import com.travelpackageapp.views.LoginView;
import com.travelpackageapp.views.MainPageView;
import com.travelpackageapp.views.SignupView;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainPageController {
    private final Stage primaryStage;

    public MainPageController(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void showHome() {
        showScene(new MainPageView(primaryStage).getView(), "VacationBook");
    }

    public void handleLoginButtonClick() {
        showLogin("");
    }

    public void showLogin(String username) {
        LoginView loginView = new LoginView(
                primaryStage,
                this::showHome,
                username,
                this::showHome);
        showScene(loginView.getView(), "Log in | VacationBook");
    }

    public void handleSignupButtonClick() {
        SignupView signupView = new SignupView(
                this::showLogin,
                this::showHome,
                () -> showLogin(""));
        showScene(signupView.getView(), "Create account | VacationBook");
    }

    public void handleAdminLoginButtonClick() {
        new AdminLoginView().showAdminLoginDialog(primaryStage);
    }

    private void showScene(BorderPane view, String title) {
        Scene scene = new Scene(view, 940, 660);
        MainPageView.applyStyles(scene);
        primaryStage.setTitle(title);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
