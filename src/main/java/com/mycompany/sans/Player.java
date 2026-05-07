package com.mycompany.sans;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Player {

    double x, y;
    Rectangle shape;

    public Player(double x, double y) {
        this.x = x;
        this.y = y;

        shape = new Rectangle(20, 20, Color.BLUE);
        shape.setX(x);
        shape.setY(y);
    }

    public void update(boolean left, boolean right, boolean up, boolean down) {

        double speed = 4;

        if (left) x -= speed;
        if (right) x += speed;
        if (up) y -= speed;
        if (down) y += speed;

        shape.setX(x);
        shape.setY(y);
    }

    public Rectangle getShape() {
        return shape;
    }
}