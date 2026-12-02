package org.example.ui;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Senshi's Cauldron");
        Navigator.init(stage);
        Navigator.show(HomeScreen.build());
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

