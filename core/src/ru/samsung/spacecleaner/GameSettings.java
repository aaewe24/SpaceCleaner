package ru.samsung.spacecleaner;

public class GameSettings {

    public static final int SCREEN_WIDTH = 720;
    public static final int SCREEN_HEIGHT = 1280;

    public static final float STEP_TIME = 1f / 60;

    public static final int VELOCITY_ITERATIONS = 6;
    public static final int POSITION_ITERATIONS = 6;

    public static final float SCALE = 0.05f;

    public static final int SHIP_WIDTH = 100;
    public static final int SHIP_HEIGHT = 100;

    public static final float SHIP_FORCE_RATIO = 1f;

    public static final float TRASH_VELOCITY = 5f;

    public static final long STARTING_TRASH_APPEARANCE_COOL_DOWN = 2000;

    public static final int TRASH_WIDTH = 140;
    public static final int TRASH_HEIGHT = 100;

    public static final float BULLET_VELOCITY = 200f;

    public static final int BULLET_WIDTH = 15;
    public static final int BULLET_HEIGHT = 45;

    public static final long SHOOTING_COOL_DOWN = 1000;

    public static final short TRASH_BIT = 1;
    public static final short SHIP_BIT = 2;
    public static final short BULLET_BIT = 4;
    public static final short MEDKIT_BIT = 8;

    public static final int BONUS_TRASH_WIDTH = 100;
    public static final int BONUS_TRASH_HEIGHT = 100;

    public static final float BONUS_TRASH_SPAWN_CHANCE = 0.1f;
    public static final int BONUS_TRASH_EXTRA_SCORE = 400;

    public static final int MEDKIT_WIDTH = 60;
    public static final int MEDKIT_HEIGHT = 60;

    public static final long MEDKIT_SPAWN_COOLDOWN = 20000;

    public static final int MAX_SHIP_LIVES = 3;
}