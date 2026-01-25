package org.example.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class LanguageButton extends Button {

    private static String noImg() {
        var url = Thread.currentThread()
                .getContextClassLoader()
                .getResource("noImg.png");
        if (url == null) {
            throw new RuntimeException("noImg.png NOT FOUND on classpath");
        }
        return url.toExternalForm();
    }

    public LanguageButton(String flagPath, String languageName, Runnable onClick) {
        this(flagPath, languageName, onClick, 320, 320, 52);
    }

    public LanguageButton(String flagPath, String languageName, Runnable onClick,
                          double width, double height, double fontSize) {

        VBox content = new VBox(18);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(26));

        ImageView iv = new ImageView(new Image(
                flagPath != null && !flagPath.isEmpty() ? flagPath : noImg(),
                width * 0.65, height * 0.45, true, true
        ));
        iv.setPreserveRatio(true);
        iv.setSmooth(true);

        Label label = new Label(languageName);
        label.getStyleClass().add("lang-text");
        label.setStyle("-fx-font-size: " + fontSize + "px;");

        content.getChildren().addAll(iv, label);

        StackPane wrapper = new StackPane(content);
        wrapper.setPrefSize(width, height);

        setGraphic(wrapper);
        setPrefSize(width, height);
        getStyleClass().add("lang-card");

        setOnAction(e -> onClick.run());
    }
}
