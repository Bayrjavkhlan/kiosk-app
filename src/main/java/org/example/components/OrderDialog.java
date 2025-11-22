//// src/main/java/org/example/components/OrderDialog.java
//package org.example.components;
//
//import javafx.geometry.Insets;
//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.control.Button;
//import javafx.scene.control.Label;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.layout.*;
//import javafx.stage.*;
//
//public class OrderDialog {
//
//    private final Stage dialog;
//    private int quantity = 1;
//    private final double pricePerItem;
//    private final String productName;
//    private final String imagePath;
//    private Label totalLabel;
//
//    public OrderDialog(Stage owner, String productName, String imagePath, double pricePerItem) {
//        this.productName = productName;
//        this.imagePath = imagePath;
//        this.pricePerItem = pricePerItem;
//
//        dialog = new Stage();
//        dialog.initOwner(owner);
//        dialog.initModality(Modality.WINDOW_MODAL);
//        dialog.initStyle(StageStyle.UNDECORATED);
//        dialog.setWidth(940);
//        dialog.setHeight(960);
//
//        showQuantityScreen();
//    }
//
//    private void showQuantityScreen() {
//        // Background (илүү гүн хөх + бага зэрэг градиент мэт)
//        StackPane root = new StackPane();
//        root.setStyle("-fx-background-color: #001133; -fx-background-radius: 42;");
//        root.setPadding(new Insets(40));
//        root.setEffect(new javafx.scene.effect.DropShadow(30, javafx.scene.paint.Color.rgb(0,0,0,0.9)));
//
//        // ========== ЗУРАГ ==========
//        ImageView img = new ImageView();
//        if (imagePath != null && !imagePath.isEmpty()) {
//            try { img.setImage(new Image(imagePath, 660, 440, true, true)); }
//            catch (Exception e) { img.setImage(new Image(getClass().getResourceAsStream("/noImg.png"))); }
//        } else {
//            img.setImage(new Image(getClass().getResourceAsStream("/noImg.png")));
//        }
//        img.setFitWidth(660);
//        img.setFitHeight(440);
//        img.setPreserveRatio(true);
//        img.setSmooth(true);
//        img.setEffect(new javafx.scene.effect.DropShadow(20, javafx.scene.paint.Color.BLACK));
//
//        // ========== НЭР ==========
//        Label name = new Label(productName);
//        name.setStyle("-fx-font-size: 60px; -fx-font-weight: 900; -fx-text-fill: white;");
//
//        // ========== ТОО ХЭМЖЭЭ ==========
//        Label qtyLabel = new Label("1");
//        qtyLabel.setStyle("-fx-font-size: 160px; -fx-font-weight: 900; -fx-text-fill: #00ffaa;");
//
//        Button minus = createModernBtn("–", "#333344");
//        Button plus  = createModernBtn("+", "#00aa55");
//
//        minus.setOnAction(e -> { if (quantity > 1) { quantity--; qtyLabel.setText(String.valueOf(quantity)); updateTotal(); } });
//        plus.setOnAction( e -> { if (quantity < 99) { quantity++; qtyLabel.setText(String.valueOf(quantity)); updateTotal(); } });
//
//        HBox qtyBox = new HBox(80, minus, qtyLabel, plus);
//        qtyBox.setAlignment(Pos.CENTER);
//
//        // ========== НИЙТ ДҮН ==========
//        totalLabel = new Label("Үнийн дүн: " + formatPrice(pricePerItem) + "₮");
//        totalLabel.setStyle("-fx-font-size: 56px; -fx-font-weight: 800; -fx-text-fill: #ffdd00;");
//
//        // ========== ТӨЛБӨРИЙН ТОВЧ ==========
//        Button payBtn = new Button("ЭНД ТӨЛНӨ");
//        payBtn.setStyle("""
//            -fx-background-color: linear-gradient(to bottom, #00cc66, #00994d);
//            -fx-text-fill: white;
//            -fx-font-size: 58px;
//            -fx-font-weight: 900;
//            -fx-padding: 28 120;
//            -fx-background-radius: 50;
//            -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.7), 20, 0, 0, 8);
//            """);
//        payBtn.setOnMouseEntered(e -> payBtn.setStyle(payBtn.getStyle().replace("#00cc66", "#00ee77")));
//        payBtn.setOnMouseExited(e -> payBtn.setStyle(payBtn.getStyle().replace("#00ee77", "#00cc66")));
//        payBtn.setOnAction(e -> showQPayScreen());
//
//        // ========== БҮХЭЛ БҮТЭЦ ==========
//        VBox content = new VBox(38, img, name, qtyBox, totalLabel, payBtn);
//        content.setAlignment(Pos.CENTER);
//        content.setMaxWidth(800);
//
//        root.getChildren().add(content);
//        StackPane.setAlignment(content, Pos.CENTER);
//
//        dialog.setScene(new Scene(root));
//        dialog.show();
//    }
//
//    private void showQPayScreen() {
//        StackPane root = new StackPane();
//        root.setStyle("-fx-background-color: #001133; -fx-background-radius: 42;");
//        root.setPadding(new Insets(50));
//        root.setEffect(new javafx.scene.effect.DropShadow(30, javafx.scene.paint.Color.rgb(0,0,0,0.9)));
//
//        Label title = new Label("ТӨЛБӨР ТӨЛӨХ");
//        title.setStyle("-fx-font-size: 68px; -fx-font-weight: 900; -fx-text-fill: white;");
//
//        Label amount = new Label(totalLabel.getText());
//        amount.setStyle("-fx-font-size: 72px; -fx-font-weight: 900; -fx-text-fill: #ffdd00;");
//
//        ImageView qr = new ImageView(new Image(getClass().getResourceAsStream("/qpay_demo.png")));
//        qr.setFitWidth(560);
//        qr.setFitHeight(560);
//        qr.setEffect(new javafx.scene.effect.DropShadow(25, javafx.scene.paint.Color.BLACK));
//
//        Label hint = new Label("Утасныхаа QPay-ээр уншуулна уу");
//        hint.setStyle("-fx-font-size: 48px; -fx-text-fill: #cccccc;");
//
//        Button done = new Button("ДУУСЛАА");
//        done.setStyle("""
//            -fx-background-color: #00aa55;
//            -fx-text-fill: white;
//            -fx-font-size: 56px;
//            -fx-font-weight: 900;
//            -fx-padding: 25 100;
//            -fx-background-radius: 50;
//            """);
//        done.setOnAction(e -> dialog.close());
//
//        VBox content = new VBox(50, title, amount, qr, hint, done);
//        content.setAlignment(Pos.CENTER);
//        content.setMaxWidth(800);
//
//        root.getChildren().add(content);
//        dialog.getScene().setRoot(root);
//    }
//
//    // Илүү орчин үеийн дугуй товч
//    private Button createModernBtn(String text, String color) {
//        Button b = new Button(text);
//        b.setStyle("""
//            -fx-background-color: %s;
//            -fx-text-fill: white;
//            -fx-font-size: 110px;
//            -fx-font-weight: 900;
//            -fx-background-radius: 100;
//            -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 15, 0, 0, 6);
//            """.formatted(color));
//        b.setPrefSize(190, 190);
//        return b;
//    }
//
//    private void updateTotal() {
//        totalLabel.setText("Үнийн дүн: " + formatPrice(quantity * pricePerItem) + "₮");
//    }
//
//    private String formatPrice(double amount) {
//        return String.format("%,.0f", amount).replace(",", " ");
//    }
//
//    public void show() { dialog.show(); }
//}