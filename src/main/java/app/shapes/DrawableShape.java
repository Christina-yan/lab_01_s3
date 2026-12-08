package app.shapes;

import javafx.scene.Node;
import javafx.scene.paint.Color;

public interface DrawableShape {
    Node getNode();
    void setColor(Color color);
    void moveBy(double dx, double dy);
    boolean contains(double x, double y);
}