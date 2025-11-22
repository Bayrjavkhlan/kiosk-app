// src/main/java/org/example/components/ProductButton.java
package org.example.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;

import java.util.Objects;

public class ProductButton extends Button {

    private StackPane rootLayer; // main container


    public ProductButton(String imagePath, String name, Double price, int stock) {
        this(imagePath, name, price, stock, 320, 420);
    }

    public ProductButton(String imagePath, String name, Double price, int stock, double width, double height) {

        double finalPrice = price != null ? price : 0d;

        // ---------- Main Content ----------
        VBox mainBox = new VBox(15);
        mainBox.setAlignment(Pos.CENTER);
        mainBox.setPadding(new Insets(30, 20, 20, 20));

        ImageView iv = new ImageView(new Image(
                imagePath != null && !imagePath.isEmpty() ? imagePath :
                        Objects.requireNonNull(getClass().getResource("/noImg.png")).toExternalForm(),
                width * 0.75, height * 0.45, true, true
        ));
        iv.setPreserveRatio(true);
        iv.setSmooth(true);

        Label nameLabel = new Label(name);
        nameLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 48px;");
        nameLabel.setWrapText(true);
        nameLabel.setMaxWidth(width * 0.9);

        Label priceLabel = new Label(String.format("%,.0f", finalPrice).replace(",", " ") + "₮");
        priceLabel.setStyle("-fx-text-fill: #ffdd00; -fx-font-weight: bold; -fx-font-size: 44px;");

        mainBox.getChildren().addAll(iv, nameLabel, priceLabel);
        // ---------- Quantity Selector --------
        Button minus = new Button("–");
        minus.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 70px; -fx-font-weight: bold; -fx-background-radius: 50;");
        minus.setPrefSize(100, 100);
//        minus.setOnAction(e -> update(-1));


        Button plus = new Button("+");
        plus.setStyle("-fx-background-color: #00aa55; -fx-text-fill: white; -fx-font-size: 70px; -fx-font-weight: bold; -fx-background-radius: 50;");
        plus.setPrefSize(100, 100);
//        plus.setOnAction(e -> update(+1));

        Label quantityLabel = new Label("0");
        quantityLabel.setStyle("-fx-font-size: 90px; -fx-font-weight: bold; -fx-text-fill: #00ffaa; -fx-min-width: 140px; -fx-alignment: center;");


        // ---------- Stock Badge ----------
        Label badge = new Label(stock > 99 ? "99+" : String.valueOf(stock));
        badge.setStyle("""
    -fx-background-color: #e74c3c;
    -fx-text-fill: white;
    -fx-font-weight: bold;
    -fx-font-size: 36px;
    -fx-padding: 12;
    """);
        double size = 74;
        badge.setMinSize(size, size);
        badge.setMaxSize(size, size);
        badge.setPrefSize(size, size);
        badge.setClip(new Circle(size / 2, size / 2, size / 2));
        badge.setAlignment(Pos.CENTER);

        StackPane.setAlignment(badge, Pos.TOP_RIGHT);
        StackPane.setMargin(badge, new Insets(12, 12, 0, 0));

        // ---------- Root Layer (StackPane for overlays) ----------
        rootLayer = new StackPane(mainBox);
        rootLayer.getChildren().add(badge);

        this.setGraphic(rootLayer);
        this.setPrefSize(width, height);

        // ---------- Styling ----------
        this.setStyle("""
            -fx-background-color: #003366;
            -fx-background-radius: 28;
            -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.9), 22, 0, 0, 10);
        """);

        this.setOnMouseEntered(e -> this.setStyle(this.getStyle().replace("#003366", "#0055aa")));
        this.setOnMouseExited(e -> this.setStyle(this.getStyle().replace("#0055aa", "#003366")));
        this.setOnMousePressed(e -> this.setStyle(this.getStyle().replace("#0055aa", "#0088ff")));
        this.setOnMouseReleased(e -> this.setStyle(this.getStyle().replace("#0088ff", "#0055aa")));
    }


}
