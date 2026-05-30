package com.quyen.toweldefense.entities;

import com.badlogic.gdx.math.Vector2;

public class Player {

    private final Vector2 position;
    private final Vector2 velocity;

    public Player(float x, float y) {
        position = new Vector2(x, y);
        velocity = new Vector2();
    }

    public void update(float delta) {
        position.mulAdd(velocity, delta);

        float drag = 0.95f;
        velocity.scl(drag);
    }

    public Vector2 getPosition() {
        return position;
    }

    public Vector2 getVelocity() {
        return velocity;
    }
}
