package com.quyen.toweldefense.entities;

public class Enemy {

    public static final float WIDTH = 32f;
    public static final float HEIGHT = 32f;
    private static final float SPEED = 80f;

    private float x;
    private float y;

    private boolean alive = true;

    public Enemy(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public boolean isAlive() {
        return alive;
    }

    public void kill() {
        alive = false;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }
    public void update(float delta, Player player) {

        float dx = player.getX() - x;
        float dy = player.getY() - y;

        float len = (float)Math.sqrt(dx * dx + dy * dy);

        if (len > 0f) {
            dx /= len;
            dy /= len;

            x += dx * SPEED * delta;
            y += dy * SPEED * delta;
        }
    }
}
