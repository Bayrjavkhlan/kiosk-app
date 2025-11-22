//// src/main/java/org/example/components/ImageTextButton.java
//package org.example.components;
//
//import javafx.geometry.Insets;
//import javafx.geometry.Pos;
//import javafx.scene.control.Button;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.control.Label;
//import javafx.scene.layout.*;
//import javafx.scene.paint.Color;
//
//import java.util.Objects;
//import java.util.function.IntConsumer;
//
//public class ImageTextButton extends Button {
//
//    private static final String NO_IMG_PATH = Objects.requireNonNull(
//            ImageTextButton.class.getResource("/noImg.png")).toExternalForm();
//
//    private final StackPane overlay = new StackPane();
//    private final Label qtyLabel = new Label("1");
//    private IntConsumer onQuantityChange;
//
//    public ImageTextButton(
//            String imagePath, String text, Double price, Runnable onAction,
//            double width, double height, double fontSize, int stock
//    ) {
//        boolean showPrice = price != null && price > 0 && !price.isNaN() && !price.isInfinite();
//        double finalHeight = showPrice ? height + 60 : height;
//
//        VBox content = new VBox(showPrice ? 14 : 18);
//        content.setAlignment(Pos.CENTER);
//        content.setPadding(new Insets(35, 20, 20, 20));
//
//        ImageView iv = createImageView(imagePath, width * 0.78, showPrice ? height * 0.48 : height * 0.52);
//
//        Label name = new Label(text != null ? text : "No Name");
//        name.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: " + fontSize + "px; -fx-alignment: center;");
//        name.setWrapText(true);
//        name.setMaxWidth(width * 0.88);
//
//        content.getChildren().addAll(iv, name);
//        if (showPrice) {
//            Label priceLabel = new Label(String.format("%,.0f", price).replace(",", " ") + "₮");
//            priceLabel.setStyle("-fx-text-fill: #ffdd00; -fx-font-weight: bold; -fx-font-size: " + (fontSize * 0.85) + "px;");
//            content.getChildren().add(priceLabel);
//        }
//
//        StackPane wrapper = new StackPane(content);
//        wrapper.setPrefSize(width, finalHeight);
//
//        // Stock badge
//        if (stock >= 0) {
//            Label badge = new Label(stock > 99 ? "99+" : String.valueOf(stock));
//            badge.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: " + (fontSize * 0.55) + "px; -fx-background-radius: 999; -fx-padding: 8;");
//            badge.setMinWidth(60); badge.setMinHeight(60);
//            StackPane.setAlignment(badge, Pos.TOP_RIGHT);
//            StackPane.setMargin(badge, new Insets(12, 12, 0, 0));
//            wrapper.getChildren().add(badge);
//        }
//
//        // Quantity overlay (эхэнд нуусан)
//        overlay.setVisible(false);
//        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.7); -fx-background-radius: 20;");
//        overlay.setMaxSize(width - 40, 100);
//
//        Button minus = new Button("–");
//        minus.setStyle("-fx-background-color: #555566; -fx-text-fill: white; -fx-font-size: 60px; -fx-font-weight: bold; -fx-background-radius: 50;");
//        minus.setPrefSize(90, 90);
//        minus.setOnAction(e -> { if (onQuantityChange != null) onQuantityChange.accept(-1); });
//
//        qtyLabel.setStyle("-fx-font-size: 80px; -fx-font-weight: bold; -fx-text-fill: #00ffaa;");
//
//        Button plus = new Button("+");
//        plus.setStyle("-fx-background-color: #00aa55; -fx-text-fill: white; -fx-font-size: 60px; -fx-font-weight: bold; -fx-background-radius: 50;");
//        plus.setPrefSize(90, 90);
//        plus.setOnAction(e -> { if (onQuantityChange != null) onQuantityChange.accept(+1); });
//
//        HBox controls = new HBox(20, minus, qtyLabel, plus);
//        controls.setAlignment(Pos.CENTER);
//        overlay.getChildren().add(controls);
//
//        wrapper.getChildren().add(overlay);
//        StackPane.setAlignment(overlay, Pos.BOTTOM_CENTER);
//        StackPane.setMargin(overlay, new Insets(0, 0, 20, 0));
//
//        this.setGraphic(wrapper);
//        this.setPrefSize(width, finalHeight);
//        this.setStyle("-fx-background-color: #003366; -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 15, 0, 0, 8);");
//
//        this.setOnMouseEntered(e -> this.setStyle(this.getStyle().replace("#003366", "#0055aa")));
//        this.setOnMouseExited(e -> this.setStyle(this.getStyle().replace("#0055aa", "#003366")));
//        this.setOnMousePressed(e -> this.setStyle(this.getStyle().replace("#0055aa", "#0088ff")));
//        this.setOnMouseReleased(e -> this.setStyle(this.getStyle().replace("#0088ff", "#0055aa")));
//
//        this.setOnAction(e -> {
//            overlay.setVisible(true);
//            onAction.run();
//        });
//    }
//
//    public void updateQuantityOverlay(int qty) {
//        if (qty <= 0) {
//            overlay.setVisible(false);
//        } else {
//            qtyLabel.setText(String.valueOf(qty));
//            overlay.setVisible(true);
//        }
//    }
//
//    public void setOnQuantityChange(IntConsumer consumer) {
//        this.onQuantityChange = consumer;
//    }
//
//    private ImageView createImageView(String path, double w, double h) {
//        Image img = path != null && !path.isEmpty() ?
//                new Image(path, w, h, true, true, true) :
//                new Image(NO_IMG_PATH, w, h, true, true);
//        ImageView iv = new ImageView(img);
//        iv.setFitWidth(w); iv.setFitHeight(h); iv.setPreserveRatio(true); iv.setSmooth(true);
//        return iv;
//    }
//
//    // Хуучин constructor-ууд
//    public ImageTextButton(String imagePath, String text, Runnable onAction) { this(imagePath, text, null, onAction, 320, 300, 48, -1); }
//    public ImageTextButton(String imagePath, String text, Runnable onAction, double w, double h) { this(imagePath, text, null, onAction, w, h, 48, -1); }
//    public ImageTextButton(String imagePath, String text, Runnable onAction, double w, double h, double fs) { this(imagePath, text, null, onAction, w, h, fs, -1); }
//
//
//    // OLD double version — kept for backward compatibility
//    public ImageTextButton(String imagePath, String text, double price, Runnable onAction, double width, double height, double fontSize, int quantity) {
//        this(imagePath, text, Double.valueOf(price), onAction, width, height, fontSize, quantity);
//    }
//
//    private String formatPrice(double price) {
//        return String.format("%,.0f", price).replace(",", " ");
//    }
//
//
//}