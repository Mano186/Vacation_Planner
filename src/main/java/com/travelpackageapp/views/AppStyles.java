package com.travelpackageapp.views;

import javafx.scene.Scene;

public final class AppStyles {
    private AppStyles() {
    }

    public static void apply(Scene scene) {
        var stylesheet = AppStyles.class.getResource("/com/travelpackageapp/app.css");
        if (stylesheet == null) {
            throw new IllegalStateException("Application stylesheet is missing.");
        }
        scene.getStylesheets().add(stylesheet.toExternalForm());
    }
}
