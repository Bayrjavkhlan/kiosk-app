// src/main/java/org/example/components/CartItemRow.java
package org.example.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class CartItemRow extends HBox {

    public CartItemRow(
            String imagePath,
            String name,
            double price,
            int qty,
            Runnable onMinus,
            Runnable onPlus,
            Runnable onDelete
    ) {
        getStyleClass().add("cart-item");
        setAlignment(Pos.CENTER_LEFT);
        setSpacing(16);
        setPadding(new Insets(14));

        // image
        ImageView iv = new ImageView(new Image(
                imagePath,
                64, 64, true, true
        ));
        iv.getStyleClass().add("cart-thumb");

        // name + price
        Label nameLbl = new Label(name.length() > 6 ? name.substring(0, 6) + "…" : name);
        nameLbl.getStyleClass().add("cart-name");

        Label priceLbl = new Label(String.format("%,.0f₮", price).replace(",", " "));
        priceLbl.getStyleClass().add("cart-price");

        VBox textBox = new VBox(4, nameLbl, priceLbl);

        // controls
        Button minus = new Button("–");
        minus.getStyleClass().add("circle-btn");
        minus.setOnAction(e -> onMinus.run());

        Label qtyLbl = new Label(String.valueOf(qty));
        qtyLbl.getStyleClass().add("cart-qty");

        Button plus = new Button("+");
        plus.getStyleClass().add("circle-btn");
        plus.setOnAction(e -> onPlus.run());

        Button del = new Button("🗑");
        del.getStyleClass().add("icon-btn");
        del.setOnAction(e -> onDelete.run());

        HBox controls = new HBox(10, minus, qtyLbl, plus, del);
        controls.setAlignment(Pos.CENTER_RIGHT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        getChildren().addAll(iv, textBox, spacer, controls);
    }
}
