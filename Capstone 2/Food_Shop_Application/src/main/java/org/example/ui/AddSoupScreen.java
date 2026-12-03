package org.example.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.enums.IngredientType;
import org.example.enums.Size;
import org.example.enums.SoupType;
import org.example.model.DungeonSoup;
import org.example.model.Ingredient;
import org.example.model.Order;
import org.example.model.SignatureSoup;
import org.example.services.IngredientFileManager;
import javafx.util.StringConverter;

import java.util.ArrayList;

public class AddSoupScreen {

    private final Order order;

    private final ComboBox<SoupType> soupBox = new ComboBox<>();
    private final ComboBox<Size> sizeBox = new ComboBox<>();
    private final ComboBox<String> specialBox = new ComboBox<>();

    // One row per ingredient: the template, the "pick" box, and the "extra" box.
    private final ArrayList<IngredientRow> rows = new ArrayList<>();

    public AddSoupScreen(Order order) {
        this.order = order;
    }

    // Small helper class that keeps an ingredient together with its two checkboxes.
    private static class IngredientRow {
        Ingredient template;
        CheckBox pick;
        CheckBox extra;

        IngredientRow(Ingredient template) {
            this.template = template;

            String label = template.getName();
            if (template.isPremium()) {
                label += "  (Premium +$2.00)";
            }

            this.pick = new CheckBox(label);
            this.pick.getStyleClass().add("topping-box");

            this.extra = new CheckBox("Extra");
            this.extra.getStyleClass().add("topping-box");
            this.extra.setDisable(true);

            // "Extra" can only be ticked once the ingredient is picked.
            this.pick.selectedProperty().addListener((obs, was, isNow) -> {
                extra.setDisable(!isNow);
                if (!isNow) {
                    extra.setSelected(false);
                }
            });
        }
    }

    public StackPane getView() {

        Label heading = new Label("BUILD YOUR SOUP");
        heading.getStyleClass().add("title");

        // Soup type, size, special option
        // Build the dropdown from the soup names. Signature soups are marked clearly.
        soupBox.getItems().addAll(SoupType.values());

        // Displays "Hippogriff Soup  ⭐ SIGNATURE" for the signature soup.
        soupBox.setConverter(new javafx.util.StringConverter<SoupType>() {
            @Override
            public String toString(SoupType type) {
                if (type == null) return "";
                if (type == SoupType.HIPPOGRIFF_SOUP) {
                    return type.getDisplayName() + "  ⭐ SIGNATURE";
                }
                return type.getDisplayName();
            }

            @Override
            public SoupType fromString(String text) {
                return null;
            }
        });


        soupBox.setPromptText("Select your soup");

        sizeBox.getItems().addAll(Size.values());
        sizeBox.setPromptText("Select size");

        sizeBox.setConverter(new StringConverter<Size>() {
            @Override
            public String toString(Size size) {
                if (size == null) return "";
                double price = new DungeonSoup(size, SoupType.values()[0]).calculatePrice();
                return size.getBowlLabel() + " - $" + String.format("%.2f", price);
            }

            @Override
            public Size fromString(String text) {
                return null;
            }
        });

        specialBox.getItems().addAll(
                "None", "Extra Hot", "Dragon-Fire Spiced", "Toasted Croutons");
        specialBox.setValue("None");

        VBox choices = new VBox(10,
                sectionLabel("Soup type"), soupBox,
                sectionLabel("Size"), sizeBox);
        choices.setAlignment(Pos.CENTER_LEFT);

        // Toppings, grouped by IngredientType
        VBox toppings = new VBox(8);
        toppings.setAlignment(Pos.CENTER_LEFT);

        ArrayList<Ingredient> all =
                new IngredientFileManager().loadIngredients("ingredients.csv");

        for (IngredientType type : IngredientType.values()) {

            boolean headingAdded = false;

            for (Ingredient ingredient : all) {

                if (ingredient.getType() != type) continue;

                if (!headingAdded) {
                    toppings.getChildren().add(sectionLabel(type.name()));
                    headingAdded = true;
                }

                IngredientRow row = new IngredientRow(ingredient);
                rows.add(row);

                HBox line = new HBox(20, row.pick, row.extra);
                line.setAlignment(Pos.CENTER_LEFT);
                toppings.getChildren().add(line);
            }
        }

        VBox special = new VBox(10,
                sectionLabel("Special preparation (+$1.00)"), specialBox);
        special.setAlignment(Pos.CENTER_LEFT);

        VBox form = new VBox(20, choices, toppings, special);
        form.setPadding(new Insets(10, 40, 10, 40));
        form.setMaxWidth(700);

        ScrollPane scroll = new ScrollPane(form);
        scroll.setFitToWidth(true);
        scroll.setPrefHeight(480);
        scroll.setMaxWidth(760);

        Button add = new Button("ADD TO ORDER");
        add.getStyleClass().add("menu-button");
        add.setOnAction(e -> addSoupToOrder());

        Button cancel = new Button("CANCEL");
        cancel.getStyleClass().addAll("menu-button", "exit-button");
        cancel.setOnAction(e -> Navigator.show(new OrderScreen(order).getView()));

        HBox buttons = new HBox(15, add, cancel);
        buttons.setAlignment(Pos.CENTER);

        VBox content = new VBox(15, heading, scroll, buttons);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(15));

        StackPane root = new StackPane(content);
        root.getStyleClass().add("tavern");
        return root;
    }

    private void addSoupToOrder() {

        SoupType chosen = soupBox.getValue();

        if (chosen == null || sizeBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText(null);
            alert.setContentText("Please choose a soup type and a size.");
            alert.showAndWait();
            return;
        }

        DungeonSoup soup;

        if (chosen == SoupType.HIPPOGRIFF_SOUP) {
            // Signature items load a preset topping list, then stay editable.
            SignatureSoup signature = new SignatureSoup(
                    chosen.getSignatureName(), sizeBox.getValue(), chosen);
            signature.loadSignatureToppings();
            soup = signature;
        } else {
            soup = new DungeonSoup(sizeBox.getValue(), chosen);
        }



        for (IngredientRow row : rows) {
            if (row.pick.isSelected()) {
                // A NEW Ingredient for this soup, so "extra" is never shared.
                soup.addIngredient(new Ingredient(
                        row.template.getName(),
                        row.template.getType(),
                        row.template.isPremium(),
                        row.extra.isSelected()));
            }
        }

        soup.setSpecialPreparation(specialBox.getValue());

        order.addProduct(soup);

        // Go back to the order screen, which now shows the soup.
        Navigator.show(new OrderScreen(order).getView());
    }

    private Label sectionLabel(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("section-label");
        return label;
    }
}

