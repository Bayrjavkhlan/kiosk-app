package org.example.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;

import java.util.Objects;

public class ProductButton extends Button {

    public ProductButton(String imagePath, String name, Double price, int stock, double width, double height) {

        VBox main = new VBox(10);
        main.setAlignment(Pos.CENTER);
        main.setPadding(new Insets(16));

        ImageView iv = new ImageView(new Image(
                imagePath != null && !imagePath.isEmpty() ? imagePath :
                        Thread.currentThread().getContextClassLoader().getResource("noImg.png")
                .toExternalForm(),
                width * 0.85, height * 0.5, true, true
        ));

        Label nameLabel = new Label(name);
        nameLabel.getStyleClass().add("product-name");

        Label priceLabel = new Label(String.format("%,.0f₮", price).replace(",", " "));
        priceLabel.getStyleClass().add("product-price");

        main.getChildren().addAll(iv, nameLabel, priceLabel);

        Label badge = new Label(stock > 99 ? "99+" : String.valueOf(stock));
        badge.getStyleClass().add("badge");

        StackPane root = new StackPane(main, badge);
        StackPane.setAlignment(badge, Pos.TOP_RIGHT);
        StackPane.setMargin(badge, new Insets(10));

        setGraphic(root);
        setPrefSize(width, height);
        getStyleClass().add("card");
    }
}
