package com.mycompany.sans;

import java.util.List;

public class Boss {

    private List<Bullet> bullets;
    private int tick = 0;

    public Boss(List<Bullet> bullets) {
        this.bullets = bullets;
    }

    public void update() {

        tick++;

        // patrón básico tipo Sans
        if (tick % 50 == 0) {
            spawnCircle(400, 100, 24);
        }
    }

    private void spawnCircle(double cx, double cy, int count) {

        for (int i = 0; i < count; i++) {

            double angle = 2 * Math.PI * i / count;

            double dx = Math.cos(angle);
            double dy = Math.sin(angle);

            bullets.add(new Bullet(cx, cy, dx, dy));
        }
    }
}