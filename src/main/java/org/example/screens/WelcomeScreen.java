package org.example.screens;

import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.components.LanguageButton;
import org.example.i18n.Lang;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class WelcomeScreen {

    private final Scene scene;
    private final Label clockLabel;
    private final Label dateLabel;

    private String img(String path) {
        var url = getClass().getClassLoader().getResource(path);
        if (url == null) throw new RuntimeException("Image not found: " + path);
        return url.toExternalForm();
    }

    private static final String[] MN_WEEKDAYS = {
            "Ням", "Даваа", "Мягмар", "Лхагва", "Пүрэв", "Баасан", "Бямба"
    };

    public WelcomeScreen(Stage stage) {

        clockLabel = new Label();
        clockLabel.getStyleClass().add("welcome-clock");

        dateLabel = new Label();
        dateLabel.getStyleClass().add("welcome-date");

        VBox timeBox = new VBox(10, clockLabel, dateLabel);
        timeBox.setAlignment(Pos.CENTER);

        AnimationTimer timer = new AnimationTimer() {
            private final DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm:ss");
            private final DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("yyyy.MM.dd");

            @Override
            public void handle(long now) {
                LocalDateTime nowTime = LocalDateTime.now();
                clockLabel.setText(nowTime.format(timeFmt));

                int dayOfWeek = nowTime.getDayOfWeek().getValue();
                String weekdayMn = MN_WEEKDAYS[dayOfWeek % 7];
                dateLabel.setText(weekdayMn + ", " + nowTime.format(dateFmt));
            }
        };
        timer.start();

        Label title = new Label("Тавтай морилно уу");
        title.getStyleClass().add("welcome-title");

        Label subtitle = new Label("Хэл сонгоно уу / Choose your language");
        subtitle.getStyleClass().add("welcome-subtitle");

        LanguageButton btnMongolian = new LanguageButton(
                img("flags/mongolia.png"),
                "МОНГОЛ",
                () -> {
                    Lang.set("mn");
                    new ProductScreen(stage).show(stage);
                }
        );

        LanguageButton btnEnglish = new LanguageButton(
                img("flags/usa.png"),
                "ENGLISH",
                () -> {
                    Lang.set("en");
                    new ProductScreen(stage).show(stage);
                }
        );

        HBox buttonBox = new HBox(100, btnMongolian, btnEnglish);
        buttonBox.setAlignment(Pos.CENTER);

        VBox titleBox = new VBox(40, title, subtitle, buttonBox);
        titleBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(100, timeBox, titleBox);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(60));
        root.getStyleClass().add("welcome-root");

        scene = new Scene(root);
        scene.getStylesheets().add(
                ClassLoader.getSystemResource("theme/theme.css").toExternalForm()
        );
        scene.setCursor(javafx.scene.Cursor.NONE);
    }

    public Scene getScene() {
        return scene;
    }
}
