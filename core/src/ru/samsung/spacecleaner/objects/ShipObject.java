package ru.samsung.spacecleaner.objects;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.TimeUtils;

import ru.samsung.spacecleaner.GameSettings;

public class ShipObject extends GameObject {

    int livesLeft;
    long lastShotTime;

    public ShipObject(
            int x,
            int y,
            int width,
            int height,
            String texturePath,
            World world
    ) {
        super(
                texturePath,
                x,
                y,
                width,
                height,
                GameSettings.SHIP_BIT,
                world
        );

        body.setLinearDamping(10);

        livesLeft = GameSettings.MAX_SHIP_LIVES;
    }

    private void putInFrame() {
        if (getY() > (GameSettings.SCREEN_HEIGHT / 2f - height / 2f)) {
            setY(GameSettings.SCREEN_HEIGHT / 2 - height / 2);
        }

        if (getY() <= (height / 2f)) {
            setY(height / 2);
        }

        if (getX() < (-width / 2f)) {
            setX(GameSettings.SCREEN_WIDTH);
        }

        if (getX() > (GameSettings.SCREEN_WIDTH + width / 2f)) {
            setX(0);
        }
    }

    public void move(Vector3 vector3) {
        float fx = vector3.x - getX();
        float fy = vector3.y - getY();

        body.applyForceToCenter(
                new Vector2(
                        fx * GameSettings.SHIP_FORCE_RATIO,
                        fy * GameSettings.SHIP_FORCE_RATIO
                ),
                true
        );
    }

    public boolean needToShoot() {
        if (TimeUtils.millis() - lastShotTime >= GameSettings.SHOOTING_COOL_DOWN) {
            lastShotTime = TimeUtils.millis();
            return true;
        }

        return false;
    }

    @Override
    public void hit() {
        livesLeft -= 1;
    }

    public void heal() {
        if (livesLeft < GameSettings.MAX_SHIP_LIVES) {
            livesLeft += 1;
        }
    }

    public boolean isAlive() {
        return livesLeft > 0;
    }

    public int getLiveLeft() {
        return livesLeft;
    }

    @Override
    public void draw(SpriteBatch batch) {
        putInFrame();
        super.draw(batch);
    }
}