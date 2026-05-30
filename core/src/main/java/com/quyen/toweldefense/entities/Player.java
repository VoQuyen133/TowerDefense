package com.quyen.toweldefense.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;

public class Player {

    private static final float MAX_SPEED    = 200f; // pixels/sec
    private static final float ACCELERATION = 600f; // pixels/sec²
    private static final float DRAG         = 800f; // pixels/sec² deceleration when no input

    public static final float WIDTH  = 32f;
    public static final float HEIGHT = 32f;

    private final Vector2 position = new Vector2();
    private final Vector2 velocity = new Vector2();

    public Player(float startX, float startY) {
        position.set(startX, startY);
    }

    public void update(float delta) {
        // --- Input ---
        float inputX = 0f;
        float inputY = 0f;

        if (Gdx.input.isKeyPressed(Input.Keys.A)) inputX -= 1f;
        if (Gdx.input.isKeyPressed(Input.Keys.D)) inputX += 1f;
        if (Gdx.input.isKeyPressed(Input.Keys.S)) inputY -= 1f;
        if (Gdx.input.isKeyPressed(Input.Keys.W)) inputY += 1f;

        // Normalize diagonal input so you don't move faster diagonally
        float inputLen = (float) Math.sqrt(inputX * inputX + inputY * inputY);
        if (inputLen > 0f) {
            inputX /= inputLen;
            inputY /= inputLen;
        }

        // --- Acceleration ---
        boolean hasInput = inputLen > 0f;

        if (hasInput) {
            velocity.x += inputX * ACCELERATION * delta;
            velocity.y += inputY * ACCELERATION * delta;
        }

        // --- Drag (applied when no input, or always on each axis without input) ---
        if (!hasInput) {
            float speed = velocity.len();
            if (speed > 0f) {
                float drop = DRAG * delta;
                // Reduce speed by drag, but never overshoot zero
                float newSpeed = Math.max(0f, speed - drop);
                velocity.scl(newSpeed / speed);
            }
        }

        // --- Clamp to max speed ---
        if (velocity.len() > MAX_SPEED) {
            velocity.nor().scl(MAX_SPEED);
        }

        // --- Move ---
        position.x += velocity.x * delta;
        position.y += velocity.y * delta;
    }

    public float getX() { return position.x; }
    public float getY() { return position.y; }
}
