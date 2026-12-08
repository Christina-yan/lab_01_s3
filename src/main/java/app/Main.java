package app;

import app.calculator.CalculatorApp;
import app.shapes.ShapesApp;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите номер задания: 1 (Калькулятор) или 2 (Фигуры)");
            return;
        }
        switch (args[0]) {
            case "1" -> CalculatorApp.main(args);
            case "2" -> ShapesApp.main(args);
            default -> System.out.println("Неверный аргумент. Используйте 1 или 2.");
        }
    }
}