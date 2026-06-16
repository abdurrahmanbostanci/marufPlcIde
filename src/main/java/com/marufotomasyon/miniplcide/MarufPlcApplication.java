package com.marufotomasyon.miniplcide;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class MarufPlcApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MarufPlcApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1920, 1080);
        stage.setTitle("Maruf Otomasyon PLC IDE ");
        stage.getIcons().add(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/com/marufotomasyon/miniplcide/marufotomasyon512.png"))));
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}
