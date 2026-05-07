package com.mycompany.sans;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Bullet {

    double x, y;
    double dx, dy;

    Rectangle shape;

    public Bullet(double x, double y, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;

        shape = new Rectangle(10, 10, Color.RED);
        shape.setX(x);
        shape.setY(y);
    }

    public void update() {
        x += dx * 3;
        y += dy * 3;

        shape.setX(x);
        shape.setY(y);
    }

    public boolean collides(Player p) {
        return x < p.x + 20 && x + 10 > p.x &&
               y < p.y + 20 && y + 10 > p.y;
    }

    public Rectangle getShape() {
        return shape;
    }
}