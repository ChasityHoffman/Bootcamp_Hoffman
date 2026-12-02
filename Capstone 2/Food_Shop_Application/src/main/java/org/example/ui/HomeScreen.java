package org.example.ui;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.model.Order;

public class HomeScreen {

    public static StackPane build() {

        Label title = new Label("SENSHI'S CAULDRON");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Fresh Monster Cuisine");
        subtitle.getStyleClass().add("subtitle");

        VBox content = new VBox(20);
        content.setAlignment(Pos.CENTER);
        content.getChildren().addAll(title, subtitle);

        var imageUrl = HomeScreen.class.getResource("/images/cauldron.png");
        if (imageUrl != null) {
            ImageView cauldron = new ImageView(new Image(imageUrl.toExternalForm()));
            cauldron.setFitHeight(260);
            cauldron.setPreserveRatio(true);
            content.getChildren().add(cauldron);
        }

        Button newOrder = new Button("NEW ORDER");
        newOrder.getStyleClass().add("menu-button");
        newOrder.setOnAction(e -> Navigator.show(new OrderScreen(new Order()).getView()));


        Button exit = new Button("EXIT");
        exit.getStyleClass().addAll("menu-button", "exit-button");
        exit.setOnAction(e -> Platform.exit());

        content.getChildren().addAll(newOrder, exit);

        StackPane root = new StackPane(content);
        root.getStyleClass().add("tavern");
        return root;
    }
}

