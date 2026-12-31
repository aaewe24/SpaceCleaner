package ru.samsung.spacecleaner.objects;

import com.badlogic.gdx.physics.box2d.World;

import ru.samsung.spacecleaner.GameResources;

public class BonusTrashObject extends TrashObject {

    public BonusTrashObject(
            int width,
            int height,
            World world
    ) {
        super(
                width,
                height,
                GameResources.BONUS_TRASH_IMG_PATH,
                world
        );
    }
}