package com.mycompany.sans;

import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.input.KeyEvent;
import javafx.scene.shape.Rectangle;

import java.util.*;

public class GameLoop {

    private Group root = new Group();

    private Player player;
    private Boss boss;

    private List<Bullet> bullets = new ArrayList<>();

    private boolean left, right, up, down;

    public GameLoop() {

        player = new Player(400, 500);
        boss = new Boss(bullets);

        root.getChildren().add(player.getShape());
    }

    public Group getRoot() {
        return root;
    }

    public void start() {

        AnimationTimer timer = new AnimationTimer() {

            @Override
            public void handle(long now) {
                update();
            }
        };

        timer.start();
    }

    private void update() {

        player.update(left, right, up, down);

        boss.update();

        for (Bullet b : bullets) {
            b.update();
        }

        checkCollisions();
        render();
    }

    private void render() {

        root.getChildren().removeIf(n -> n instanceof Rectangle && n != player.getShape());

        for (Bullet b : bullets) {
            root.getChildren().add(b.getShape());
        }
    }

    private void checkCollisions() {
        for (Bullet b : bullets) {
            if (b.collides(player)) {
                System.out.println("💀 HIT!");
            }
        }
    }

    public void onKeyPressed(KeyEvent e) {
        switch (e.getCode()) {
            case A -> left = true;
            case D -> right = true;
            case W -> up = true;
            case S -> down = true;
        }
    }

    public void onKeyReleased(KeyEvent e) {
        switch (e.getCode()) {
            case A -> left = false;
            case D -> right = false;
            case W -> up = false;
            case S -> down = false;
        }
    }
}