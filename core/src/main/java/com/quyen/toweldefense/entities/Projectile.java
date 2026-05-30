package com.quyen.toweldefense.entities;

import com.badlogic.gdx.math.Vector2;

public class Projectile {

    public static final float WIDTH = 8f;
    public static final float HEIGHT = 8f;

    private static final float SPEED = 400f;

    private final Vector2 position = new Vector2();
    private final Vector2 velocity = new Vector2();

    public Projectile(
        float startX,
        float startY,
        float directionX,
        float directionY) {

        position.set(startX, startY);

        velocity.set(directionX, directionY)
            .nor()
            .scl(SPEED);
    }

    public void update(float delta) {
        position.mulAdd(velocity, delta);
    }

    public float getX() {
        return position.x;
    }

    public float getY() {
        return position.y;
    }
    public boolean isOutOfBounds(float screenWidth) {
        return position.x > screenWidth;
    }
}
