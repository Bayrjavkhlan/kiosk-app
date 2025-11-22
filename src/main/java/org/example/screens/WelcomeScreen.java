// WelcomeScreen.java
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
import org.example.components.LanguageButton;
import org.example.i18n.Lang;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class WelcomeScreen {

    private final Scene scene;
    private final Label clockLabel;
    private final Label dateLabel;

    // Монгол гаргийн нэрс (та өөрөө оруулж болно)
    private static final String[] MN_WEEKDAYS = {
            "Ням", "Даваа", "Мягмар", "Лхагва", "Пүрэв", "Баасан", "Бямба"
    };

    public WelcomeScreen(Stage stage) {

        // === ЦАГ + ӨДӨР ===
        clockLabel = new Label();
        clockLabel.setStyle("-fx-font-size: 56px; -fx-font-weight: bold; -fx-text-fill: white;");

        dateLabel = new Label();
        dateLabel.setStyle("-fx-font-size: 42px; -fx-text-fill: #cccccc;");

        VBox timeBox = new VBox(10, clockLabel, dateLabel);
        timeBox.setAlignment(Pos.CENTER);

        // Реал тайм шинэчлэлт
        AnimationTimer timer = new AnimationTimer() {
            private final DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm:ss");
            private final DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("yyyy.MM.dd");

            @Override
            public void handle(long now) {
                LocalDateTime nowTime = LocalDateTime.now();
                clockLabel.setText(nowTime.format(timeFmt));

                int dayOfWeek = nowTime.getDayOfWeek().getValue();
                String weekdayMn = MN_WEEKDAYS[dayOfWeek % 7];
                String dateStr = nowTime.format(dateFmt);
                dateLabel.setText(weekdayMn + ", " + dateStr);
            }
        };
        timer.start();

        // === Гарчиг ===
        Label title = new Label("Тавтай морилно уу");
        title.setStyle("-fx-font-size: 64px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitle = new Label("Хэл сонгоно уу / Choose your language");
        subtitle.setStyle("-fx-font-size: 38px; -fx-text-fill: #cccccc;");


        LanguageButton btnMongolian = new LanguageButton(
                Objects.requireNonNull(getClass().getResource("/flags/mongolia.png")).toExternalForm(),
                "МОНГОЛ",
                () -> {
                    Lang.set("mn");
                    new ProductScreen(stage).show(stage);
                }
        );

        LanguageButton btnEnglish = new LanguageButton(
                Objects.requireNonNull(getClass().getResource("/flags/usa.png")).toExternalForm(),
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
        root.setStyle("-fx-background-color: #001133;");

        scene = new Scene(root);
        scene.setCursor(javafx.scene.Cursor.NONE);
    }

    public Scene getScene() {
        return scene;
    }
}