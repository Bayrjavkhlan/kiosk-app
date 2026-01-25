package org.example.screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import org.example.components.CartItemRow;
import org.example.components.ProductButton;
import org.example.i18n.Lang;

import java.util.HashMap;
import java.util.Map;

public class ProductScreen {

    private Scene scene;
    private final Map<Integer, Integer> cart = new HashMap<>();
    private final Label totalLabel;
    private final Button payButton;
    private final VBox cartItemsList;

    private final String[] names = {"Espresso", "Iced Tea", "Macaron", "Cake", "Wrap", "Salad", "Burger", "Steak"};
    private final double[] prices = {4500, 3500, 6800, 5000, 8900, 7500, 10000, 20000};
    private final int[] stock = {12, 8, 5, 10, 120, 3, 1, 7};

    public ProductScreen(Stage stage) {

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // ===== TOP BAR =====
        Label title = new Label(Lang.get("pleaseChooseProduct"));
        title.getStyleClass().add("h1");

        HBox topBox = new HBox(title);
        topBox.setAlignment(Pos.CENTER);
        topBox.getStyleClass().add("top-bar");
        root.setTop(topBox);

        // ===== PRODUCT GRID =====
        GridPane grid = new GridPane();
        grid.setHgap(40);
        grid.setVgap(40);
        grid.setAlignment(Pos.CENTER);

        for (int i = 0; i < names.length; i++) {
            int id = i;
            ProductButton btn = new ProductButton(null, names[i], prices[i], stock[i], 300, 380);
            btn.setOnAction(e -> addToCart(id));
            grid.add(btn, i % 4, i / 4);
        }
        root.setCenter(grid);

        // ===== CART PANEL =====
        Label cartTitle = new Label("Таны сагс");
        cartTitle.getStyleClass().add("cart-title");

        cartItemsList = new VBox(12);
        ScrollPane scroll = new ScrollPane(cartItemsList);
        scroll.setFitToWidth(true);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        VBox cartPane = new VBox(20, cartTitle, scroll);
        cartPane.setPrefWidth(450);
        cartPane.getStyleClass().add("cart-panel");

        VBox.setVgrow(scroll, Priority.ALWAYS);
        root.setRight(cartPane);

        // ===== BOTTOM BAR =====
        totalLabel = new Label("Нийт: 0₮");
        totalLabel.getStyleClass().add("h1");

        payButton = new Button("Төлөх");
        payButton.getStyleClass().add("btn-primary");
        payButton.setDisable(true);
        payButton.setOnAction(e -> {
            var map = new HashMap<String, PaymentScreen.CartItem>();

            for (var entry : cart.entrySet()) {
                int id = entry.getKey();
                int qty = entry.getValue();

                map.put(names[id],
                    new PaymentScreen.CartItem(
                        names[id], prices[id], qty
                    )
                );
            }

            double total = cart.entrySet().stream()
                    .mapToDouble(en -> en.getValue() * prices[en.getKey()])
                    .sum();

            PaymentScreen ps = new PaymentScreen(
                    stage,
                    map,
                    total,
                    () -> System.out.println("Checking payment..."),
                    () -> stage.setScene(scene)
            );

            stage.setScene(ps.getScene());
        }); 


        Button back = new Button(Lang.get("back"));
        back.getStyleClass().add("btn-ghost");
        back.setOnAction(e -> stage.setScene(new WelcomeScreen(stage).getScene()));

        HBox bottomContent = new HBox(80, back, totalLabel, payButton);
        bottomContent.setAlignment(Pos.CENTER);

        VBox bottom = new VBox(bottomContent);
        bottom.getStyleClass().add("bottom-bar");
        root.setBottom(bottom);

        scene = new Scene(root, 1600, 1000);
        scene.getStylesheets().add(
                ClassLoader.getSystemResource("theme/theme.css").toExternalForm()
        );
        scene.setCursor(javafx.scene.Cursor.NONE);

        updateCartDisplay();
    }

    private void addToCart(int id) {
        int qty = cart.getOrDefault(id, 0) + 1;
        if (qty <= stock[id]) {
            cart.put(id, qty);
            updateTotal();
            updateCartDisplay();
        }
    }

    private void updateCartDisplay() {
        cartItemsList.getChildren().clear();

        if (cart.isEmpty()) {
            Label empty = new Label("Сагс хоосон");
            empty.getStyleClass().add("muted");
            cartItemsList.getChildren().add(empty);
            return;
        }

        for (var e : cart.entrySet()) {
            int id = e.getKey();
            int qty = e.getValue();

            CartItemRow row = new CartItemRow(
                    "/noImg.png",
                    names[id],
                    prices[id],
                    qty,
                    () -> { if (qty > 1) cart.put(id, qty - 1); else cart.remove(id); updateTotal(); updateCartDisplay(); },
                    () -> { if (qty < stock[id]) cart.put(id, qty + 1); updateTotal(); updateCartDisplay(); },
                    () -> { cart.remove(id); updateTotal(); updateCartDisplay(); }
            );

            cartItemsList.getChildren().add(row);
        }
    }

    private void updateTotal() {
        double total = cart.entrySet().stream()
                .mapToDouble(e -> e.getValue() * prices[e.getKey()])
                .sum();

        totalLabel.setText("Нийт: " + String.format("%,.0f", total).replace(",", " ") + "₮");
        payButton.setDisable(total == 0);
    }

    public void show(Stage stage) {
        stage.setScene(scene);
        stage.setFullScreen(true);
    }
}
