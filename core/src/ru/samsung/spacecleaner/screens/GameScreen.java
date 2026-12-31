
package ru.samsung.spacecleaner.screens;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

import ru.samsung.spacecleaner.GameResources;
import ru.samsung.spacecleaner.GameSettings;
import ru.samsung.spacecleaner.GameSession;
import ru.samsung.spacecleaner.GameState;
import ru.samsung.spacecleaner.SpaceCleanerGame;
import ru.samsung.spacecleaner.managers.MemoryManager;
import ru.samsung.spacecleaner.objects.BonusTrashObject;
import ru.samsung.spacecleaner.objects.BulletObject;
import ru.samsung.spacecleaner.objects.MedkitObject;
import ru.samsung.spacecleaner.objects.ShipObject;
import ru.samsung.spacecleaner.objects.TrashObject;
import ru.samsung.spacecleaner.views.ButtonView;
import ru.samsung.spacecleaner.views.ImageView;
import ru.samsung.spacecleaner.views.LiveView;
import ru.samsung.spacecleaner.views.MovingBackgroundView;
import ru.samsung.spacecleaner.views.RecordsListView;
import ru.samsung.spacecleaner.views.TextView;

public class GameScreen extends ScreenAdapter {

    private static final int MEDKIT_SPAWN_PADDING = 50;
    private static final int MEDKIT_SPAWN_ATTEMPTS = 20;
    private static final int MEDKIT_HORIZONTAL_PADDING = 30;

    SpaceCleanerGame spaceCleanerGame;

    ShipObject shipObject;
    GameSession gameSession;

    ArrayList<TrashObject> trashArray;
    ArrayList<BulletObject> bulletArray;
    ArrayList<MedkitObject> medkitArray;

    MovingBackgroundView backgroundView;

    ImageView topBlackoutView;
    ImageView fullBlackoutView;

    LiveView liveView;

    TextView scoreTextView;
    TextView pauseTextView;
    TextView recordsTextView;
    TextView newRecordTextView;

    RecordsListView recordsListView;

    ButtonView pauseButton;
    ButtonView homeButton;
    ButtonView continueButton;
    ButtonView settingsPauseButton;
    ButtonView homeButton2;

    public GameScreen(SpaceCleanerGame spaceCleanerGame) {
        this.spaceCleanerGame = spaceCleanerGame;

        gameSession = new GameSession();

        trashArray = new ArrayList<>();
        bulletArray = new ArrayList<>();
        medkitArray = new ArrayList<>();

        shipObject = new ShipObject(
                GameSettings.SCREEN_WIDTH / 2,
                150,
                GameSettings.SHIP_WIDTH,
                GameSettings.SHIP_HEIGHT,
                GameResources.SHIP_IMG_PATH,
                spaceCleanerGame.world
        );

        backgroundView = new MovingBackgroundView(
                GameResources.BACKGROUND_IMG_PATH
        );

        topBlackoutView = new ImageView(
                0,
                1180,
                GameResources.BLACKOUT_TOP_IMG_PATH
        );

        fullBlackoutView = new ImageView(
                0,
                0,
                GameResources.BLACKOUT_FULL_IMG_PATH
        );

        liveView = new LiveView(305, 1215);

        scoreTextView = new TextView(
                spaceCleanerGame.commonWhiteFont,
                50,
                1215
        );

        scoreTextView.setText("Score: " + 100);

        GlyphLayout pauseLayout = new GlyphLayout(
                spaceCleanerGame.commonWhiteFont,
                "PAUSED"
        );

        pauseTextView = new TextView(
                spaceCleanerGame.commonWhiteFont,
                (GameSettings.SCREEN_WIDTH - pauseLayout.width) / 2,
                820,
                "PAUSED"
        );

        pauseButton = new ButtonView(
                605,
                1200,
                46,
                54,
                GameResources.PAUSE_IMG_PATH
        );

        continueButton = new ButtonView(
                140,
                560,
                440,
                70,
                spaceCleanerGame.commonBlackFont,
                GameResources.BUTTON_LONG_BG_IMG_PATH,
                "continue"
        );

        settingsPauseButton = new ButtonView(
                140,
                465,
                440,
                70,
                spaceCleanerGame.commonBlackFont,
                GameResources.BUTTON_LONG_BG_IMG_PATH,
                "settings"
        );

        homeButton = new ButtonView(
                140,
                370,
                440,
                70,
                spaceCleanerGame.commonBlackFont,
                GameResources.BUTTON_LONG_BG_IMG_PATH,
                "home"
        );

        recordsListView = new RecordsListView(
                spaceCleanerGame.commonWhiteFont,
                590
        );

        GlyphLayout recordsLayout = new GlyphLayout(
                spaceCleanerGame.largeWhiteFont,
                "Last records"
        );

        recordsTextView = new TextView(
                spaceCleanerGame.largeWhiteFont,
                (GameSettings.SCREEN_WIDTH - recordsLayout.width) / 2,
                850,
                "Last records"
        );

        GlyphLayout newRecordLayout = new GlyphLayout(
                spaceCleanerGame.commonWhiteFont,
                "New record!"
        );

        newRecordTextView = new TextView(
                spaceCleanerGame.commonWhiteFont,
                (GameSettings.SCREEN_WIDTH - newRecordLayout.width) / 2,
                770,
                "New record!"
        );

        homeButton2 = new ButtonView(
                280,
                365,
                160,
                70,
                spaceCleanerGame.commonBlackFont,
                GameResources.BUTTON_SHORT_BG_IMG_PATH,
                "Home"
        );
    }

    public void startNewGame() {
        restartGame();
    }

    @Override
    public void render(float delta) {
        handleInput();

        if (gameSession.getState() == GameState.PLAYING) {

            if (gameSession.shouldSpawnTrash()) {

                TrashObject trashObject;

                if (MathUtils.randomBoolean(
                        GameSettings.BONUS_TRASH_SPAWN_CHANCE
                )) {

                    trashObject = new BonusTrashObject(
                            GameSettings.BONUS_TRASH_WIDTH,
                            GameSettings.BONUS_TRASH_HEIGHT,
                            spaceCleanerGame.world
                    );

                } else {

                    trashObject = new TrashObject(
                            GameSettings.TRASH_WIDTH,
                            GameSettings.TRASH_HEIGHT,
                            GameResources.TRASH_IMG_PATH,
                            spaceCleanerGame.world
                    );
                }

                trashArray.add(trashObject);
            }

            if (gameSession.shouldSpawnMedkit(
                    shipObject.getLiveLeft(),
                    !medkitArray.isEmpty()
            )) {
                spawnMedkit();
            }

            if (shipObject.needToShoot()) {
                BulletObject laserBullet = new BulletObject(
                        shipObject.getX(),
                        shipObject.getY() + shipObject.getHeight() / 2,
                        GameSettings.BULLET_WIDTH,
                        GameSettings.BULLET_HEIGHT,
                        GameResources.BULLET_IMG_PATH,
                        spaceCleanerGame.world
                );

                bulletArray.add(laserBullet);

                if (spaceCleanerGame.audioManager.isSoundOn) {
                    spaceCleanerGame.audioManager.shootSound.play();
                }
            }

            updateTrash();
            updateBullets();

            backgroundView.move();

            gameSession.updateScore();

            scoreTextView.setText(
                    "Score: " + gameSession.getScore()
            );

            spaceCleanerGame.stepWorld();

            updateMedkits();

            liveView.setLeftLives(shipObject.getLiveLeft());

            if (!shipObject.isAlive()) {
                gameSession.endGame();

                recordsListView.setRecords(
                        MemoryManager.loadRecordsTable()
                );
            }
        }

        draw();
    }

    private void spawnMedkit() {

        float minX = GameSettings.MEDKIT_WIDTH / 2f
                + MEDKIT_HORIZONTAL_PADDING;

        float maxX = GameSettings.SCREEN_WIDTH
                - GameSettings.MEDKIT_WIDTH / 2f
                - MEDKIT_HORIZONTAL_PADDING;

        for (int i = 0; i < MEDKIT_SPAWN_ATTEMPTS; i++) {

            int x = MathUtils.random((int) minX, (int) maxX);

            float y = GameSettings.SCREEN_HEIGHT
                    + GameSettings.MEDKIT_HEIGHT / 2f;

            if (isMedkitPositionFree(x, y)) {
                medkitArray.add(
                        new MedkitObject(spaceCleanerGame.world, x)
                );
                return;
            }
        }
    }

    private boolean isMedkitPositionFree(float x, float y) {

        for (TrashObject trash : trashArray) {

            float trashWidth;
            float trashHeight;

            if (trash instanceof BonusTrashObject) {
                trashWidth = GameSettings.BONUS_TRASH_WIDTH;
                trashHeight = GameSettings.BONUS_TRASH_HEIGHT;
            } else {
                trashWidth = GameSettings.TRASH_WIDTH;
                trashHeight = GameSettings.TRASH_HEIGHT;
            }

            float distanceX = Math.abs(x - trash.getX());
            float distanceY = Math.abs(y - trash.getY());

            float minDistanceX = (
                    GameSettings.MEDKIT_WIDTH + trashWidth
            ) / 2f + MEDKIT_SPAWN_PADDING;

            float minDistanceY = (
                    GameSettings.MEDKIT_HEIGHT + trashHeight
            ) / 2f + MEDKIT_SPAWN_PADDING;

            if (distanceX < minDistanceX
                    && distanceY < minDistanceY) {
                return false;
            }
        }

        return true;
    }

    private void handleInput() {
        if (Gdx.input.isTouched()) {
            spaceCleanerGame.touch = spaceCleanerGame.camera.unproject(
                    new Vector3(
                            Gdx.input.getX(),
                            Gdx.input.getY(),
                            0
                    )
            );

            switch (gameSession.getState()) {

                case PLAYING:

                    if (Gdx.input.justTouched()
                            && pauseButton.isHit(
                            spaceCleanerGame.touch.x,
                            spaceCleanerGame.touch.y
                    )) {
                        gameSession.pauseGame();
                    } else {
                        shipObject.move(spaceCleanerGame.touch);
                    }

                    break;

                case PAUSED:

                    if (Gdx.input.justTouched()) {

                        if (continueButton.isHit(
                                spaceCleanerGame.touch.x,
                                spaceCleanerGame.touch.y
                        )) {
                            gameSession.resumeGame();

                        } else if (settingsPauseButton.isHit(
                                spaceCleanerGame.touch.x,
                                spaceCleanerGame.touch.y
                        )) {
                            spaceCleanerGame.settingsScreen.setReturnScreen(this);

                            spaceCleanerGame.setScreen(
                                    spaceCleanerGame.settingsScreen
                            );

                        } else if (homeButton.isHit(
                                spaceCleanerGame.touch.x,
                                spaceCleanerGame.touch.y
                        )) {
                            spaceCleanerGame.setScreen(
                                    spaceCleanerGame.menuScreen
                            );
                        }
                    }

                    break;

                case ENDED:

                    if (Gdx.input.justTouched()
                            && homeButton2.isHit(
                            spaceCleanerGame.touch.x,
                            spaceCleanerGame.touch.y
                    )) {
                        spaceCleanerGame.setScreen(
                                spaceCleanerGame.menuScreen
                        );
                    }

                    break;
            }
        }
    }

    private void draw() {
        spaceCleanerGame.camera.update();

        spaceCleanerGame.batch.setProjectionMatrix(
                spaceCleanerGame.camera.combined
        );

        ScreenUtils.clear(Color.CLEAR);

        spaceCleanerGame.batch.begin();

        backgroundView.draw(spaceCleanerGame.batch);

        shipObject.draw(spaceCleanerGame.batch);

        for (TrashObject trash : trashArray) {
            trash.draw(spaceCleanerGame.batch);
        }

        for (MedkitObject medkit : medkitArray) {
            medkit.draw(spaceCleanerGame.batch);
        }

        for (BulletObject bullet : bulletArray) {
            bullet.draw(spaceCleanerGame.batch);
        }

        topBlackoutView.draw(spaceCleanerGame.batch);

        scoreTextView.draw(spaceCleanerGame.batch);
        liveView.draw(spaceCleanerGame.batch);
        pauseButton.draw(spaceCleanerGame.batch);

        if (gameSession.getState() == GameState.PAUSED) {

            fullBlackoutView.draw(spaceCleanerGame.batch);

            pauseTextView.draw(spaceCleanerGame.batch);
            continueButton.draw(spaceCleanerGame.batch);
            settingsPauseButton.draw(spaceCleanerGame.batch);
            homeButton.draw(spaceCleanerGame.batch);

        } else if (gameSession.getState() == GameState.ENDED) {

            fullBlackoutView.draw(spaceCleanerGame.batch);

            recordsTextView.draw(spaceCleanerGame.batch);

            if (gameSession.isNewRecord()) {
                spaceCleanerGame.commonWhiteFont.setColor(Color.GOLD);
                newRecordTextView.draw(spaceCleanerGame.batch);
                spaceCleanerGame.commonWhiteFont.setColor(Color.WHITE);
            }

            recordsListView.draw(spaceCleanerGame.batch);
            homeButton2.draw(spaceCleanerGame.batch);
        }

        spaceCleanerGame.batch.end();
    }

    private void updateTrash() {
        for (int i = 0; i < trashArray.size(); i++) {

            TrashObject trash = trashArray.get(i);

            boolean hasToBeDestroyed =
                    !trash.isAlive() || !trash.isInFrame();

            if (!trash.isAlive()) {

                if (trash instanceof BonusTrashObject) {
                    gameSession.bonusDestructionRegistration();
                } else {
                    gameSession.destructionRegistration();
                }

                if (spaceCleanerGame.audioManager.isSoundOn) {
                    spaceCleanerGame.audioManager.explosionSound.play(0.2f);
                }
            }

            if (hasToBeDestroyed) {
                spaceCleanerGame.world.destroyBody(
                        trash.getBody()
                );

                trash.dispose();

                trashArray.remove(i--);
            }
        }
    }

    private void updateBullets() {
        for (int i = 0; i < bulletArray.size(); i++) {

            if (bulletArray.get(i).hasToBeDestroyed()) {

                spaceCleanerGame.world.destroyBody(
                        bulletArray.get(i).getBody()
                );

                bulletArray.get(i).dispose();

                bulletArray.remove(i--);
            }
        }
    }

    private void updateMedkits() {
        for (int i = 0; i < medkitArray.size(); i++) {

            MedkitObject medkit = medkitArray.get(i);

            if (!medkit.isAlive() || !medkit.isInFrame()) {

                spaceCleanerGame.world.destroyBody(
                        medkit.getBody()
                );

                medkit.dispose();

                medkitArray.remove(i--);
            }
        }
    }

    private void restartGame() {

        for (int i = 0; i < trashArray.size(); i++) {
            TrashObject trash = trashArray.get(i);

            spaceCleanerGame.world.destroyBody(
                    trash.getBody()
            );

            trash.dispose();

            trashArray.remove(i--);
        }

        for (int i = 0; i < bulletArray.size(); i++) {
            BulletObject bullet = bulletArray.get(i);

            spaceCleanerGame.world.destroyBody(
                    bullet.getBody()
            );

            bullet.dispose();

            bulletArray.remove(i--);
        }

        for (int i = 0; i < medkitArray.size(); i++) {
            MedkitObject medkit = medkitArray.get(i);

            spaceCleanerGame.world.destroyBody(
                    medkit.getBody()
            );

            medkit.dispose();

            medkitArray.remove(i--);
        }

        if (shipObject != null) {
            spaceCleanerGame.world.destroyBody(
                    shipObject.getBody()
            );

            shipObject.dispose();
        }

        shipObject = new ShipObject(
                GameSettings.SCREEN_WIDTH / 2,
                150,
                GameSettings.SHIP_WIDTH,
                GameSettings.SHIP_HEIGHT,
                GameResources.SHIP_IMG_PATH,
                spaceCleanerGame.world
        );

        gameSession.startGame();
        scoreTextView.setText("Score: 0");
        liveView.setLeftLives(shipObject.getLiveLeft());
    }

    @Override
    public void dispose() {
        shipObject.dispose();

        for (TrashObject trash : trashArray) {
            trash.dispose();
        }

        for (BulletObject bullet : bulletArray) {
            bullet.dispose();
        }

        for (MedkitObject medkit : medkitArray) {
            medkit.dispose();
        }

        backgroundView.dispose();

        topBlackoutView.dispose();
        fullBlackoutView.dispose();

        liveView.dispose();

        scoreTextView.dispose();
        pauseTextView.dispose();
        recordsTextView.dispose();
        newRecordTextView.dispose();
        recordsListView.dispose();

        pauseButton.dispose();
        homeButton.dispose();
        continueButton.dispose();
        settingsPauseButton.dispose();
        homeButton2.dispose();
    }
}
