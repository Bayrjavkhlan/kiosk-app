// src/main/java/org/example/components/LanguageButton.java
package org.example.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.Objects;

public class LanguageButton extends Button {

    private static final String NO_IMG_PATH = Objects.requireNonNull(
            LanguageButton.class.getResource("/noImg.png")).toExternalForm();

    public LanguageButton(String flagPath, String languageName, Runnable onClick) {
        this(flagPath, languageName, onClick, 320, 320, 52);
    }

    public LanguageButton(String flagPath, String languageName, Runnable onClick, double width, double height, double fontSize) {

        VBox content = new VBox(20);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(30));

        ImageView iv = new ImageView(new Image(
                flagPath != null && !flagPath.isEmpty() ? flagPath : NO_IMG_PATH,
                width * 0.7, height * 0.5, true, true
        ));
        iv.setPreserveRatio(true);
        iv.setSmooth(true);

        Label label = new Label(languageName);
        label.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: " + fontSize + "px;");

        content.getChildren().addAll(iv, label);

        StackPane wrapper = new StackPane(content);
        wrapper.setPrefSize(width, height);

        this.setGraphic(wrapper);
        this.setPrefSize(width, height);
        this.setStyle("""
            -fx-background-color: #003366;
            -fx-background-radius: 24;
            -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 20, 0, 0, 10);
            """);

        this.setOnMouseEntered(e -> this.setStyle(this.getStyle().replace("#003366", "#0055aa")));
        this.setOnMouseExited(e -> this.setStyle(this.getStyle().replace("#0055aa", "#003366")));
        this.setOnMousePressed(e -> this.setStyle(this.getStyle().replace("#0055aa", "#0088ff")));
        this.setOnMouseReleased(e -> this.setStyle(this.getStyle().replace("#0088ff", "#0055aa")));

        this.setOnAction(e -> onClick.run());
    }
}