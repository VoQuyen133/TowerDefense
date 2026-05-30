package com.quyen.toweldefense.screens;
import com.quyen.toweldefense.entities.Enemy;
import com.quyen.toweldefense.entities.Projectile;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.quyen.toweldefense.entities.Player;
import com.badlogic.gdx.Input;
import java.util.ArrayList;
import java.util.List;


public class GameScreen implements Screen {
    private final List<Projectile> projectiles = new ArrayList<>();
    private final ShapeRenderer shapeRenderer = new ShapeRenderer();
    private final Player player;
    private Enemy enemy;
    private int score = 0;

    private Enemy spawnEnemy() {

        float x = (float)(Math.random() * Gdx.graphics.getWidth());
        float y = (float)(Math.random() * Gdx.graphics.getHeight());

        return new Enemy(x, y);
    }

    public GameScreen() {
        float centerX = Gdx.graphics.getWidth()  / 2f - Player.WIDTH  / 2f;
        float centerY = Gdx.graphics.getHeight() / 2f - Player.HEIGHT / 2f;
        player = new Player(centerX, centerY);
        enemy = new Enemy(600, 300);
        enemy = spawnEnemy();
    }

    @Override
    public void render(float delta) {
        // Clear screen
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {

            float bulletX =
                player.getX() + Player.WIDTH / 2f - Projectile.WIDTH / 2f;

            float bulletY =
                player.getY() + Player.HEIGHT / 2f - Projectile.HEIGHT / 2f;

            float mouseX = Gdx.input.getX();
            float mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
            float directionX = mouseX - bulletX;
            float directionY = mouseY - bulletY;
            projectiles.add(
                new Projectile(
                    bulletX,
                    bulletY,
                    directionX,
                    directionY
                )
            );
        }

        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        player.update(delta);

        projectiles.removeIf(projectile -> {
            projectile.update(delta);
            return projectile.isOutOfBounds(Gdx.graphics.getWidth());
        });


        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(1f, 1f, 1f, 1f);

// draw player
        shapeRenderer.rect(
            player.getX(),
            player.getY(),
            Player.WIDTH,
            Player.HEIGHT
        );
        shapeRenderer.setColor(1f, 0f, 0f, 1f);

        if (enemy.isAlive()) {
            shapeRenderer.rect(
                enemy.getX(),
                enemy.getY(),
                Enemy.WIDTH,
                Enemy.HEIGHT
            );
        }
        if (enemy.isAlive()) {
            enemy.update(delta, player);
        }

// draw projectiles
        for (Projectile projectile : projectiles) {
            shapeRenderer.rect(
                projectile.getX(),
                projectile.getY(),
                Projectile.WIDTH,
                Projectile.HEIGHT
            );
        }
        for (Projectile projectile : projectiles) {

            if (!enemy.isAlive()) {
                break;
            }

            if (overlaps(
                projectile.getX(),
                projectile.getY(),
                Projectile.WIDTH,
                Projectile.HEIGHT,

                enemy.getX(),
                enemy.getY(),
                Enemy.WIDTH,
                Enemy.HEIGHT)) {

                enemy.kill();
                enemy = spawnEnemy();
                score++;

            }
        }

        shapeRenderer.end();
        if (Gdx.input.isKeyJustPressed(Input.Keys.P)) {
            System.out.println("Projectile Count = " + projectiles.size());
        }
    }

    @Override public void show()   {}
    @Override public void resize(int width, int height) {}
    @Override public void pause()  {}
    @Override public void resume() {}
    @Override public void hide()   {}

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
    private boolean overlaps(
        float ax, float ay, float aw, float ah,
        float bx, float by, float bw, float bh) {

        return ax < bx + bw
            && ax + aw > bx
            && ay < by + bh
            && ay + ah > by;
    }
}
