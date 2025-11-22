// src/main/java/org/example/components/QuantitySelector.java
package org.example.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

import java.util.function.IntConsumer;

public class QuantitySelector extends HBox {

    private int quantity = 0;
    private final Label qtyLabel = new Label("0");

    private IntConsumer onChange;

    public QuantitySelector() {
        this(0);
    }

    public QuantitySelector(int initialQty) {
        this.quantity = Math.max(0, initialQty);

        setSpacing(25);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(15));
        setStyle("-fx-background-color: rgba(0,0,0,0.5); -fx-background-radius: 20;");

        // Prevent clicks from triggering ProductButton
        setPickOnBounds(true);
        setMouseTransparent(false);

        Button minus = new Button("–");
        minus.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 70px; -fx-font-weight: bold; -fx-background-radius: 50;");
        minus.setPrefSize(100, 100);
        minus.setOnAction(e -> update(-1));

        qtyLabel.setStyle("-fx-font-size: 90px; -fx-font-weight: bold; -fx-text-fill: #00ffaa; -fx-min-width: 140px; -fx-alignment: center;");

        Button plus = new Button("+");
        plus.setStyle("-fx-background-color: #00aa55; -fx-text-fill: white; -fx-font-size: 70px; -fx-font-weight: bold; -fx-background-radius: 50;");
        plus.setPrefSize(100, 100);
        plus.setOnAction(e -> update(+1));

        getChildren().addAll(minus, qtyLabel, plus);
    }

    private void update(int delta) {
        quantity = Math.max(0, quantity + delta);
        qtyLabel.setText(String.valueOf(quantity));

        if (onChange != null) onChange.accept(quantity);
    }

    public void setQuantity(int qty) {
        quantity = Math.max(0, qty);
        qtyLabel.setText(String.valueOf(quantity));
    }

    public int getQuantity() {
        return quantity;
    }

    public void setOnQuantityChange(IntConsumer consumer) {
        this.onChange = consumer;
    }
}
