package app.shapes;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ShapesApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(ShapesApp.class.getResource("/app/shapes.fxml"));
        Scene scene = new Scene(loader.load(), 800, 600);
        stage.setTitle("Геометрические фигуры (JavaFX)");
        stage.setMinWidth(500);
        stage.setMinHeight(400);
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}