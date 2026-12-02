package org.example.ui;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.enums.DrinkFlavor;
import org.example.enums.SideType;
import org.example.enums.Size;
import org.example.model.Drink;
import org.example.model.Order;
import org.example.model.Product;
import org.example.model.Side;

import java.util.Optional;

public class OrderScreen {

    private final Order order;
    private final ListView<Product> itemList = new ListView<>();
    private final Label totalLabel = new Label();

    public OrderScreen(Order order) {
        this.order = order;
    }

    public StackPane getView() {

        Label heading = new Label("YOUR ORDER");
        heading.getStyleClass().add("title");

        itemList.getStyleClass().add("order-list");
        itemList.setMaxWidth(700);
        itemList.setPrefHeight(300);

        totalLabel.getStyleClass().add("order-total");

        Button addSoup = new Button("1) ADD SOUP");
        addSoup.getStyleClass().add("menu-button");
        addSoup.setOnAction(e -> addSoup());

        Button addDrink = new Button("2) ADD DRINK");
        addDrink.getStyleClass().add("menu-button");
        addDrink.setOnAction(e -> addDrink());

        Button addSide = new Button("3) ADD SIDE");
        addSide.getStyleClass().add("menu-button");
        addSide.setOnAction(e -> addSide());

        Button checkout = new Button("4) CHECKOUT");
        checkout.getStyleClass().add("menu-button");
        checkout.setOnAction(e -> checkout());

        Button cancel = new Button("0) CANCEL ORDER");
        cancel.getStyleClass().addAll("menu-button", "exit-button");
        cancel.setOnAction(e -> Navigator.show(HomeScreen.build()));

        HBox row1 = new HBox(15, addSoup, addDrink, addSide);
        row1.setAlignment(Pos.CENTER);

        HBox row2 = new HBox(15, checkout, cancel);
        row2.setAlignment(Pos.CENTER);

        VBox content = new VBox(18, heading, itemList, totalLabel, row1, row2);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        refresh();

        StackPane root = new StackPane(content);
        root.getStyleClass().add("tavern");
        return root;
    }

    // Redraws the list and total from the Order object.
    private void refresh() {
        itemList.setItems(FXCollections.observableArrayList(order.getProducts()));
        totalLabel.setText("Total: $" + String.format("%.2f", order.calculateTotal()));
    }

    private void addSoup() {
        // Placeholder. The next step replaces this with the Add Soup screen.
        info("Add Soup", "The soup builder is coming in the next step.");
    }

    private void addDrink() {
        Size size = choose("Add Drink", "Select drink size:", Size.values());
        if (size == null) return;

        DrinkFlavor flavor = choose("Add Drink", "Select drink flavor:", DrinkFlavor.values());
        if (flavor == null) return;

        order.addProduct(new Drink(size, flavor));
        refresh();
    }

    private void addSide() {
        Size size = choose("Add Side", "Select side size:", Size.values());
        if (size == null) return;

        SideType type = choose("Add Side", "Select side:", SideType.values());
        if (type == null) return;

        order.addProduct(new Side(size, type));
        refresh();
    }

    private void checkout() {
        // Rule: an order with 0 soups must contain a drink or a side.
        // An order with nothing in it fails this rule.
        if (order.getProducts().isEmpty()) {
            info("Cannot check out", "Add a soup, a drink, or a side first.");
            return;
        }
        // Placeholder. A later step replaces this with the Checkout screen.
        System.out.println(order);
        info("Checkout", "The checkout screen is coming in a later step.");
    }

    // Reusable pop-up that lets the user pick one value from a list.
    private <T> T choose(String title, String header, T[] options) {
        ChoiceDialog<T> dialog = new ChoiceDialog<>(options[0], options);
        dialog.setTitle(title);
        dialog.setHeaderText(header);
        Optional<T> result = dialog.showAndWait();
        return result.orElse(null);
    }

    private void info(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

