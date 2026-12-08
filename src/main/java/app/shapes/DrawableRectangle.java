package app.shapes;

import geometry2d.Rectangle;
import javafx.scene.Node;
import javafx.scene.paint.Color;

public class DrawableRectangle implements DrawableShape {
    private final Rectangle model;
    private final javafx.scene.shape.Rectangle view;

    public DrawableRectangle(double x, double y, double width, double height, Color color) {
        this.model = new Rectangle(width, height);
        this.view = new javafx.scene.shape.Rectangle(x, y, width, height);
        this.view.setFill(color);
        this.view.setStroke(Color.BLACK);
    }

    @Override public Node getNode() { return view; }
    @Override public void setColor(Color color) { view.setFill(color); }
    @Override public void moveBy(double dx, double dy) {
        view.setX(view.getX() + dx);
        view.setY(view.getY() + dy);
    }
    @Override public boolean contains(double x, double y) { return view.contains(x, y); }
}