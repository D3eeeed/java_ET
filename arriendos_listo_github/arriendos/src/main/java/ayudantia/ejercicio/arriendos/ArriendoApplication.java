package ayudantia.ejercicio.arriendos;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ArriendoApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ArriendoApplication.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 560);
        stage.setTitle("Gestión de arriendos");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
