package org.example.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.model.Order;
import org.example.services.ReceiptWriter;

public class CheckoutScreen {

    private final Order order;

    public CheckoutScreen(Order order) {
        this.order = order;
    }

    public StackPane getView() {

        Label heading = new Label("CHECKOUT");
        heading.getStyleClass().add("title");

        Label verify = new Label("Please check that your order is correct:");
        verify.getStyleClass().add("subtitle");

        // Read-only box showing every item, its toppings, and the total.
        TextArea details = new TextArea(order.toString());
        details.setEditable(false);
        details.getStyleClass().add("receipt-area");
        details.setMaxWidth(700);
        details.setPrefHeight(380);

        Button confirm = new Button("CONFIRM ORDER");
        confirm.getStyleClass().add("menu-button");
        confirm.setOnAction(e -> {
            new ReceiptWriter().saveReceipt(order);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText("Order placed! Your receipt has been saved.");
            alert.showAndWait();

            Navigator.show(HomeScreen.build());
        });

        Button back = new Button("BACK TO ORDER");
        back.getStyleClass().add("menu-button");
        back.setOnAction(e -> Navigator.show(new OrderScreen(order).getView()));

        Button cancel = new Button("CANCEL ORDER");
        cancel.getStyleClass().addAll("menu-button", "exit-button");
        cancel.setOnAction(e -> Navigator.show(HomeScreen.build()));

        HBox buttons = new HBox(15, confirm, back, cancel);
        buttons.setAlignment(Pos.CENTER);

        VBox content = new VBox(18, heading, verify, details, buttons);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        StackPane root = new StackPane(content);
        root.getStyleClass().add("tavern");
        return root;
    }
}

