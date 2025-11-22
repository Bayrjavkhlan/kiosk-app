package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.screens.WelcomeScreen;

public class KioskApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("My Kiosk");

        WelcomeScreen welcomeScreen = new WelcomeScreen(primaryStage);
        Scene scene = welcomeScreen.getScene();

        primaryStage.setScene(scene);

        // Hide cursor (now safe because scene is attached)
        scene.setCursor(javafx.scene.Cursor.NONE);

        // True kiosk mode
        primaryStage.setFullScreen(true);
        primaryStage.setFullScreenExitHint("");  // no "press ESC" hint
        primaryStage.setAlwaysOnTop(true);

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}