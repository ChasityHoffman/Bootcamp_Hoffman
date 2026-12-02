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
import org.example.enums.SideType;
import org.example.enums.Size;
import org.example.model.Order;
import org.example.model.Side;

public class AddSideScreen {

    private final Order order;

    private final ComboBox<SideType> sideBox = new ComboBox<>();
    private final ComboBox<Size> sizeBox = new ComboBox<>();

    public AddSideScreen(Order order) {
        this.order = order;
    }

    public StackPane getView() {

        Label heading = new Label("CHOOSE YOUR SIDE");
        heading.getStyleClass().add("title");

        sideBox.getItems().addAll(SideType.values());
        sideBox.setPromptText("Select side");

        sizeBox.getItems().addAll(Size.values());
        sizeBox.setPromptText("Select size");

        // Shows "Small - $3.99" instead of the raw enum name.
        sizeBox.setConverter(new StringConverter<Size>() {
            @Override
            public String toString(Size size) {
                if (size == null) return "";
                double price = new Side(size, SideType.values()[0]).calculatePrice();
                return size.getPlainLabel() + " - $" + String.format("%.2f", price);
            }

            @Override
            public Size fromString(String text) {
                return null;
            }
        });

        VBox form = new VBox(10,
                sectionLabel("Side"), sideBox,
                sectionLabel("Size"), sizeBox);
        form.setAlignment(Pos.CENTER_LEFT);
        form.setMaxWidth(400);

        Button add = new Button("ADD TO ORDER");
        add.getStyleClass().add("menu-button");
        add.setOnAction(e -> addSideToOrder());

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

    private void addSideToOrder() {

        if (sideBox.getValue() == null || sizeBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText(null);
            alert.setContentText("Please choose a side and a size.");
            alert.showAndWait();
            return;
        }

        order.addProduct(new Side(sizeBox.getValue(), sideBox.getValue()));
        Navigator.show(new OrderScreen(order).getView());
    }

    private Label sectionLabel(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("section-label");
        return label;
    }
}

