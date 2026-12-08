package app.calculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

public class CalculatorController {
    @FXML private TextField display;
    @FXML private Label errorLabel;

    private double accumulator = 0;
    private String pendingOp = null;
    private boolean startNewNumber = true;
    private boolean errorState = false;

    @FXML
    public void initialize() {
        display.addEventFilter(KeyEvent.KEY_TYPED, e -> {
            String ch = e.getCharacter();
            if (!ch.matches("[0-9.\\-]")) e.consume();
        });
    }

    @FXML
    private void onDigit(ActionEvent e) {
        if (errorState) clearAll();
        String digit = ((Button) e.getSource()).getText();
        if (startNewNumber) {
            display.setText(digit);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + digit);
        }
    }

    @FXML
    private void onDot() {
        if (errorState) clearAll();
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    @FXML
    private void onOperator(ActionEvent e) {
        if (errorState) return;
        String op = ((Button) e.getSource()).getText();
        double current = parseDisplay();
        if (pendingOp != null) current = apply(accumulator, current, pendingOp);
        accumulator = current;
        pendingOp = op;
        startNewNumber = true;
        display.setText(format(accumulator));
    }

    @FXML
    private void onEquals() {
        if (errorState || pendingOp == null) return;
        double current = parseDisplay();
        double result = apply(accumulator, current, pendingOp);

        if (Double.isNaN(result)) {
            errorState = true;
            errorLabel.setText("Ошибка: деление на ноль");
            display.setText("Error");
        } else {
            display.setText(format(result));
            accumulator = result;
        }
        pendingOp = null;
        startNewNumber = true;
    }

    @FXML
    private void onClear() { clearAll(); }

    private void clearAll() {
        display.setText("0");
        accumulator = 0;
        pendingOp = null;
        startNewNumber = true;
        errorState = false;
        errorLabel.setText("");
    }

    private double parseDisplay() {
        try { return Double.parseDouble(display.getText()); }
        catch (NumberFormatException e) { return 0; }
    }

    private double apply(double a, double b, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> b == 0 ? Double.NaN : a / b;
            default -> b;
        };
    }

    private String format(double v) {
        if (v == Math.rint(v) && !Double.isInfinite(v)) return String.valueOf((long) v);
        return String.valueOf(v);
    }
}