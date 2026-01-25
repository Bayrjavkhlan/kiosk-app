// src/main/java/org/example/screens/PaymentScreen.java
package org.example.screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Map;

public class PaymentScreen {

    private final Scene scene;

    public PaymentScreen(
            Stage stage,
            Map<String, CartItem> cart,
            double total,
            Runnable onCheck,
            Runnable onBack
    ) {

        VBox root = new VBox(24);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.getStyleClass().add("payment-root");

        // ===== QR BOX =====
        StackPane qrBox = new StackPane();
        qrBox.getStyleClass().add("qr-box");
        qrBox.setPrefSize(360, 360);

        var url = getClass().getClassLoader().getResource("qr.png");
        if (url == null) throw new RuntimeException("qr.png not found");

        ImageView qr = new ImageView(new Image(
                url.toExternalForm(),
                260, 260, true, true
        ));

        qrBox.getChildren().add(qr);

        // ===== CART SUMMARY =====
        VBox summary = new VBox(10);
        summary.setAlignment(Pos.CENTER_LEFT);
        summary.getStyleClass().add("payment-summary");
        summary.setMaxWidth(360);

        for (var e : cart.values()) {
            Label row = new Label(
                    e.name + " × " + e.qty + " = " +
                    String.format("%,.0f₮", e.qty * e.price).replace(",", " ")
            );
            row.getStyleClass().add("payment-item");
            summary.getChildren().add(row);
        }

        Label totalLabel = new Label(
                "Нийт: " + String.format("%,.0f₮", total).replace(",", " ")
        );
        totalLabel.getStyleClass().add("payment-total");

        summary.getChildren().add(totalLabel);

        // ===== BUTTONS (LEFT → RIGHT) =====
        Button check = new Button("Төлбөр шалгах");
        check.getStyleClass().add("btn-primary");
        check.setOnAction(e -> onCheck.run());

        Button back = new Button("Буцах");
        back.getStyleClass().add("btn-ghost");
        back.setOnAction(e -> onBack.run());

        HBox buttons = new HBox(24, check, back);
        buttons.setAlignment(Pos.CENTER);

        root.getChildren().addAll(qrBox, summary, buttons);

        scene = new Scene(root, 520, 760);
        scene.getStylesheets().add(
                getClass().getClassLoader()
                        .getResource("theme/theme.css")
                        .toExternalForm()
        );
    }

    public Scene getScene() {
        return scene;
    }

    // helper record
    public static class CartItem {
        public String name;
        public double price;
        public int qty;

        public CartItem(String name, double price, int qty) {
            this.name = name;
            this.price = price;
            this.qty = qty;
        }
    }
        public void show(Stage stage) {
        stage.setScene(scene);
        stage.setFullScreen(true);
    }
}
