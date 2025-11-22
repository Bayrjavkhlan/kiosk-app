// src/main/java/org/example/screens/ProductScreen.java
package org.example.screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.example.components.ProductButton;
import org.example.components.QuantitySelector;
import org.example.i18n.Lang;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ProductScreen {

    private final Scene scene;
    private final Map<Integer, Integer> cart = new HashMap<>();
    private final Label totalLabel;
    private final Button payButton;

    public ProductScreen(Stage stage) {

        Label title = new Label(Lang.get("pleaseChooseProduct"));
        title.setStyle("-fx-font-size: 56px; -fx-font-weight: bold; -fx-text-fill: white;");

        GridPane grid = new GridPane();
        grid.setHgap(70);
        grid.setVgap(70);
        grid.setAlignment(Pos.CENTER);



        double[] prices = {0, 2000, 3000, 5000, 2500, 3000, 10000, 20000};
        int[] stock = {12, 0, 5, 8, 120, 3, 1, 7};

        for (int i = 0; i < 8; i++) {
            final int id = i;
            final double price = prices[i];

            ProductButton btn = new ProductButton(
                    null,
                    "Product " + (i + 1),
                    price > 0 ? price : null,
                    stock[i]
            );
            QuantitySelector qnt = new QuantitySelector();
            VBox Product = new VBox(0, btn, qnt);


            grid.add(Product, i % 4, i / 4);
        }



        // ========== НИЙТ ДҮН + ТӨЛБӨРИЙН ТОВЧ ==========
        totalLabel = new Label("Нийт: 0₮");
        totalLabel.setStyle("-fx-font-size: 56px; -fx-font-weight: bold; -fx-text-fill: #ffdd00;");

        payButton = new Button("ТӨЛӨХ");
        payButton.setDisable(true);
        payButton.setStyle("-fx-background-color: #333344; -fx-text-fill: #666666; -fx-font-size: 56px; -fx-font-weight: bold; -fx-padding: 20 100; -fx-background-radius: 50;");
        payButton.setOnAction(e -> System.out.println("Төлбөр төлнө: " + totalLabel.getText()));

        HBox footer = new HBox(100, totalLabel, payButton);
        footer.setAlignment(Pos.CENTER);

        // ========== БУЦАХ ТОВЧ ==========
        Button backButton = new Button(Lang.get("back"));
        backButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #cccccc; -fx-font-size: 56px; -fx-font-weight: bold; -fx-padding: 20;");
        backButton.setOnAction(e -> stage.setScene(new WelcomeScreen(stage).getScene()));

        HBox bottom = new HBox(150, backButton, footer);
        bottom.setAlignment(Pos.CENTER);
        bottom.setPadding(new Insets(80, 0, 100, 0));

        VBox root = new VBox(70, title, grid, bottom);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #001133;");

        scene = new Scene(root, 1600, 1000);
        scene.setCursor(javafx.scene.Cursor.NONE);
    }

    private void updateTotal() {
        double total = 0;
        double[] prices = {0, 2000, 3000, 5000, 2500, 3000, 10000, 20000};
        for (Map.Entry<Integer, Integer> e : cart.entrySet()) {
            total += e.getValue() * prices[e.getKey()];
        }
        totalLabel.setText("Нийт: " + String.format("%,.0f", total).replace(",", " ") + "₮");

        boolean hasItems = total > 0;
        payButton.setDisable(!hasItems);
        payButton.setStyle(hasItems
                ? "-fx-background-color: #00aa55; -fx-text-fill: white; -fx-font-size: 56px; -fx-font-weight: bold; -fx-padding: 20 100; -fx-background-radius: 50;"
                : "-fx-background-color: #333344; -fx-text-fill: #666666; -fx-font-size: 56px; -fx-font-weight: bold; -fx-padding: 20 100; -fx-background-radius: 50;");
    }

    public void show(Stage stage) {
        stage.setScene(scene);
        stage.setFullScreen(true);
    }
}