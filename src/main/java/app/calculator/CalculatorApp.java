package app.calculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CalculatorApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(CalculatorApp.class.getResource("/app/calculator.fxml"));
        Scene scene = new Scene(loader.load(), 320, 480);
        stage.setTitle("Калькулятор");
        stage.setMinWidth(260);
        stage.setMinHeight(400);
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}