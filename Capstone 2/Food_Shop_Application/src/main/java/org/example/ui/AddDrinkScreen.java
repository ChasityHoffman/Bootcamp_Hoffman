package org.example.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
import org.example.enums.DrinkFlavor;
import org.example.enums.Size;
import org.example.model.Drink;
import org.example.model.Order;

public class AddDrinkScreen {

    private final Order order;

    private final ComboBox<DrinkFlavor> flavorBox = new ComboBox<>();
    private final ComboBox<Size> sizeBox = new ComboBox<>();

    public AddDrinkScreen(Order order) {
        this.order = order;
    }

    public StackPane getView() {

        Label heading = new Label("CHOOSE YOUR DRINK");
        heading.getStyleClass().add("title");

        flavorBox.getItems().addAll(DrinkFlavor.values());
        flavorBox.setPromptText("Select flavor");

        sizeBox.getItems().addAll(Size.values());
        sizeBox.setPromptText("Select size");

        // Shows "Small - $2.99" instead of the raw enum name.
        sizeBox.setConverter(new StringConverter<Size>() {
            @Override
            public String toString(Size size) {
                if (size == null) return "";
                double price = new Drink(size, DrinkFlavor.values()[0]).calculatePrice();
                return size.getPlainLabel() + " - $" + String.format("%.2f", price);
            }

            @Override
            public Size fromString(String text) {
                return null;
            }
        });

        VBox form = new VBox(10,
                sectionLabel("Flavor"), flavorBox,
                sectionLabel("Size"), sizeBox);
        form.setAlignment(Pos.CENTER_LEFT);
        form.setMaxWidth(400);

        Button add = new Button("ADD TO ORDER");
        add.getStyleClass().add("menu-button");
        add.setOnAction(e -> addDrinkToOrder());

        Button cancel = new Button("CANCEL");
        cancel.getStyleClass().addAll("menu-button", "exit-button");
        cancel.setOnAction(e -> Navigator.show(new OrderScreen(order).getView()));

        HBox buttons = new HBox(15, add, cancel);
        buttons.setAlignment(Pos.CENTER);

        VBox content = new VBox(25, heading, form, buttons);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        StackPane root = new StackPane(content);
        root.getStyleClass().add("tavern");
        return root;
    }

    private void addDrinkToOrder() {

        if (flavorBox.getValue() == null || sizeBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText(null);
            alert.setContentText("Please choose a flavor and a size.");
            alert.showAndWait();
            return;
        }

        order.addProduct(new Drink(sizeBox.getValue(), flavorBox.getValue()));
        Navigator.show(new OrderScreen(order).getView());
    }

    private Label sectionLabel(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("section-label");
        return label;
    }
}

