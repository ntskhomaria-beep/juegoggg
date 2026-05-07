package com.mycompany.sans;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        GameLoop game = new GameLoop();

        Scene scene = new Scene(game.getRoot(), 800, 600);

        scene.setOnKeyPressed(game::onKeyPressed);
        scene.setOnKeyReleased(game::onKeyReleased);

        stage.setTitle("Sans Clone - Java");
        stage.setScene(scene);
        stage.show();

        game.start();
    }

    public static void main(String[] args) {
        launch();
    }
}