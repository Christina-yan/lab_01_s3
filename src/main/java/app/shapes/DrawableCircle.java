package app.shapes;

import geometry2d.Circle;
import javafx.scene.Node;
import javafx.scene.paint.Color;

public class DrawableCircle implements DrawableShape {
    private final Circle model;
    private final javafx.scene.shape.Circle view;

    public DrawableCircle(double x, double y, double radius, Color color) {
        this.model = new Circle(radius);
        this.view = new javafx.scene.shape.Circle(x, y, radius, color);
        this.view.setStroke(Color.BLACK);
    }

    @Override public Node getNode() { return view; }
    @Override public void setColor(Color color) { view.setFill(color); }
    @Override public void moveBy(double dx, double dy) {
        view.setCenterX(view.getCenterX() + dx);
        view.setCenterY(view.getCenterY() + dy);
    }
    @Override public boolean contains(double x, double y) { return view.contains(x, y); }
}