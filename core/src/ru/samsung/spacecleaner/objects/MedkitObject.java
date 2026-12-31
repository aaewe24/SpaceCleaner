package ru.samsung.spacecleaner.objects;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import ru.samsung.spacecleaner.GameResources;
import ru.samsung.spacecleaner.GameSettings;

public class MedkitObject extends GameObject {

    private boolean collected;

    public MedkitObject(World world, int x) {
        super(
                GameResources.MEDKIT_IMG_PATH,
                x,
                GameSettings.SCREEN_HEIGHT + GameSettings.MEDKIT_HEIGHT / 2,
                GameSettings.MEDKIT_WIDTH,
                GameSettings.MEDKIT_HEIGHT,
                GameSettings.MEDKIT_BIT,
                world
        );

        body.setLinearVelocity(
                new Vector2(0, -GameSettings.TRASH_VELOCITY)
        );

        body.getFixtureList().first().setSensor(true);

        collected = false;
    }

    @Override
    public void hit() {
        collected = true;
    }

    public boolean isAlive() {
        return !collected;
    }

    public boolean isInFrame() {
        return getY() + height / 2 > 0;
    }
}