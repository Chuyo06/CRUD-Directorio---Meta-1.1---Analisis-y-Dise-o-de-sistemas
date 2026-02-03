package com.jesusmanjarrez.crud;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/index.fxml"));
        stage.setTitle("CRUD Directorio");
        stage.setScene(new Scene(root, 800, 400));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}