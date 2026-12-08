package app.shapes;

import javafx.fxml.FXML;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShapesController {
    @FXML private Pane canvasPane;

    private final List<DrawableShape> shapes = new ArrayList<>();
    private final Random random = new Random();
    private DrawableShape draggedShape = null;
    private double dragOffsetX, dragOffsetY;

    @FXML
    private void onAddRectangle() {
        double w = 40 + random.nextDouble() * 80;
        double h = 40 + random.nextDouble() * 80;
        double x = random.nextDouble() * (canvasPane.getWidth() - w);
        double y = random.nextDouble() * (canvasPane.getHeight() - h);

        x = Math.max(0, x); y = Math.max(0, y);

        DrawableRectangle rect = new DrawableRectangle(x, y, w, h, randomColor());
        addShape(rect);
    }

    @FXML
    private void onAddCircle() {
        double r = 20 + random.nextDouble() * 50;
        double x = random.nextDouble() * (canvasPane.getWidth() - 2*r) + r;
        double y = random.nextDouble() * (canvasPane.getHeight() - 2*r) + r;

        x = Math.max(r, x); y = Math.max(r, y);

        DrawableCircle circle = new DrawableCircle(x, y, r, randomColor());
        addShape(circle);
    }

    private void addShape(DrawableShape shape) {
        shapes.add(shape);
        canvasPane.getChildren().add(shape.getNode());
    }

    private Color randomColor() {
        return Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble(), 0.8);
    }

    @FXML
    private void onCanvasPressed(MouseEvent e) {
        if (e.getButton() == MouseButton.SECONDARY) {
            DrawableShape target = findTopShape(e.getX(), e.getY());
            if (target != null) target.setColor(randomColor());
            return;
        }
        if (e.getButton() == MouseButton.PRIMARY) {
            DrawableShape target = findTopShape(e.getX(), e.getY());
            if (target != null) {
                target.getNode().toFront();
                shapes.remove(target);
                shapes.add(target);

                draggedShape = target;
                dragOffsetX = e.getX();
                dragOffsetY = e.getY();
            }
        }
    }

    @FXML
    private void onCanvasDragged(MouseEvent e) {
        if (draggedShape != null) {
            double dx = e.getX() - dragOffsetX;
            double dy = e.getY() - dragOffsetY;
            draggedShape.moveBy(dx, dy);
            dragOffsetX = e.getX();
            dragOffsetY = e.getY();
        }
    }

    @FXML
    private void onCanvasReleased() {
        draggedShape = null;
    }

    private DrawableShape findTopShape(double x, double y) {
        for (int i = shapes.size() - 1; i >= 0; i--) {
            if (shapes.get(i).contains(x, y)) return shapes.get(i);
        }
        return null;
    }
}