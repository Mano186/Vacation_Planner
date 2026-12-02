package com.travelpackageapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.travelpackageapp.views.MainPageView;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        MainPageView mainPageView = new MainPageView(primaryStage);
        Scene scene = new Scene(mainPageView.getView(), 940, 660);
        MainPageView.applyStyles(scene);
        primaryStage.setMinWidth(720);
        primaryStage.setMinHeight(520);
        primaryStage.setScene(scene);
        primaryStage.setTitle("VacationBook Main Page");
        primaryStage.show();

    }

    public static void main(String[] args) {
        System.out.println("App Started : v1.0.0");
        launch(args);
        
    }
}
