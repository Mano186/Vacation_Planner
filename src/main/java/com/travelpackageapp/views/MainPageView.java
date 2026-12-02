package com.travelpackageapp.views;

import com.travelpackageapp.controllers.MainPageController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class MainPageView {
    private final MainPageController controller;

    public MainPageView(Stage primaryStage) {
        this.controller = new MainPageController(primaryStage);
    }

    public BorderPane getView() {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("app-root");

        Label brand = new Label("VacationBook");
        brand.getStyleClass().add("brand");

        Button loginButton = new Button("Log in");
        loginButton.getStyleClass().add("button-secondary");
        loginButton.setOnAction(event -> controller.handleLoginButtonClick());

        Button signupButton = new Button("Create account");
        signupButton.getStyleClass().add("button-primary");
        signupButton.setOnAction(event -> controller.handleSignupButtonClick());

        Button adminButton = new Button("Admin");
        adminButton.getStyleClass().add("button-text");
        adminButton.setOnAction(event -> controller.handleAdminLoginButtonClick());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox navigation = new HBox(12, brand, spacer, adminButton, loginButton, signupButton);
        navigation.setAlignment(Pos.CENTER_LEFT);
        navigation.setPadding(new Insets(16, 36, 16, 36));
        navigation.getStyleClass().add("navigation");
        root.setTop(navigation);

        Label eyebrow = new Label("YOUR NEXT GREAT STORY STARTS HERE");
        eyebrow.getStyleClass().add("hero-eyebrow");

        Label headline = new Label("Make room for\nsomewhere new.");
        headline.getStyleClass().add("hero-title");
        headline.setWrapText(true);

        Label description = new Label(
                "Discover thoughtfully planned trips, find your next destination, "
                        + "and bring every part of your journey together.");
        description.getStyleClass().add("hero-description");
        description.setWrapText(true);
        description.setMaxWidth(620);

        Button exploreButton = new Button("Log in to explore packages");
        exploreButton.getStyleClass().add("button-light");
        exploreButton.setOnAction(event -> controller.handleLoginButtonClick());

        VBox hero = new VBox(18, eyebrow, headline, description, exploreButton);
        hero.setAlignment(Pos.CENTER_LEFT);
        hero.setPadding(new Insets(54, 60, 54, 60));
        hero.getStyleClass().add("hero-card");

        Label sectionTitle = new Label("A better way to plan");
        sectionTitle.getStyleClass().add("section-title");

        HBox features = new HBox(18,
                featureCard("01", "Find your place", "Browse destinations and curated travel packages."),
                featureCard("02", "Plan with ease", "Keep trip details and activities together."),
                featureCard("03", "Travel your way", "Create an account to manage your bookings."));
        features.setAlignment(Pos.CENTER);

        VBox content = new VBox(28, hero, sectionTitle, features);
        content.setPadding(new Insets(36));
        content.setMaxWidth(1120);
        content.setAlignment(Pos.TOP_CENTER);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.getStyleClass().add("app-scroll");
        root.setCenter(scrollPane);

        Text footer = new Text("VacationBook  ·  Find a little more wonder.");
        footer.getStyleClass().add("footer-text");
        HBox footerBox = new HBox(footer);
        footerBox.setAlignment(Pos.CENTER);
        footerBox.setPadding(new Insets(14));
        root.setBottom(footerBox);

        return root;
    }

    public static void applyStyles(Scene scene) {
        AppStyles.apply(scene);
    }

    private VBox featureCard(String number, String title, String description) {
        Label numberLabel = new Label(number);
        numberLabel.getStyleClass().add("feature-number");

        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("feature-title");

        Label descriptionLabel = new Label(description);
        descriptionLabel.getStyleClass().add("feature-description");
        descriptionLabel.setWrapText(true);

        VBox card = new VBox(12, numberLabel, titleLabel, descriptionLabel);
        card.setAlignment(Pos.TOP_LEFT);
        card.setPadding(new Insets(22));
        card.setMaxWidth(Double.MAX_VALUE);
        card.getStyleClass().add("feature-card");
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }
}
