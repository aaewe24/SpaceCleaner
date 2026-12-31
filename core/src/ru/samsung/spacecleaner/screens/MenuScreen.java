package ru.samsung.spacecleaner.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.spacecleaner.GameResources;
import ru.samsung.spacecleaner.SpaceCleanerGame;
import ru.samsung.spacecleaner.views.ButtonView;
import ru.samsung.spacecleaner.views.MovingBackgroundView;
import ru.samsung.spacecleaner.views.TextView;

public class MenuScreen extends ScreenAdapter {

    SpaceCleanerGame spaceCleanerGame;

    MovingBackgroundView backgroundView;

    TextView titleView;

    ButtonView startButtonView;
    ButtonView settingsButtonView;
    ButtonView exitButtonView;

    public MenuScreen(SpaceCleanerGame spaceCleanerGame) {
        this.spaceCleanerGame = spaceCleanerGame;

        backgroundView = new MovingBackgroundView(
                GameResources.BACKGROUND_IMG_PATH
        );

        titleView = new TextView(
                spaceCleanerGame.largeWhiteFont,
                180,
                960,
                "Space Cleaner"
        );

        startButtonView = new ButtonView(
                140,
                646,
                440,
                70,
                spaceCleanerGame.commonBlackFont,
                GameResources.BUTTON_LONG_BG_IMG_PATH,
                "start"
        );

        settingsButtonView = new ButtonView(
                140,
                551,
                440,
                70,
                spaceCleanerGame.commonBlackFont,
                GameResources.BUTTON_LONG_BG_IMG_PATH,
                "settings"
        );

        exitButtonView = new ButtonView(
                140,
                456,
                440,
                70,
                spaceCleanerGame.commonBlackFont,
                GameResources.BUTTON_LONG_BG_IMG_PATH,
                "exit"
        );
    }

    @Override
    public void render(float delta) {
        handleInput();

        spaceCleanerGame.camera.update();

        spaceCleanerGame.batch.setProjectionMatrix(
                spaceCleanerGame.camera.combined
        );

        ScreenUtils.clear(Color.CLEAR);

        spaceCleanerGame.batch.begin();

        backgroundView.draw(spaceCleanerGame.batch);
        titleView.draw(spaceCleanerGame.batch);
        exitButtonView.draw(spaceCleanerGame.batch);
        settingsButtonView.draw(spaceCleanerGame.batch);
        startButtonView.draw(spaceCleanerGame.batch);

        spaceCleanerGame.batch.end();
    }

    private void handleInput() {
        if (Gdx.input.justTouched()) {

            spaceCleanerGame.touch = spaceCleanerGame.camera.unproject(
                    new Vector3(
                            Gdx.input.getX(),
                            Gdx.input.getY(),
                            0
                    )
            );

            if (startButtonView.isHit(
                    spaceCleanerGame.touch.x,
                    spaceCleanerGame.touch.y
            )) {
                spaceCleanerGame.gameScreen.startNewGame();

                spaceCleanerGame.setScreen(
                        spaceCleanerGame.gameScreen
                );
            }

            if (exitButtonView.isHit(
                    spaceCleanerGame.touch.x,
                    spaceCleanerGame.touch.y
            )) {
                Gdx.app.exit();
            }

            if (settingsButtonView.isHit(
                    spaceCleanerGame.touch.x,
                    spaceCleanerGame.touch.y
            )) {
                spaceCleanerGame.settingsScreen.setReturnScreen(this);

                spaceCleanerGame.setScreen(
                        spaceCleanerGame.settingsScreen
                );
            }
        }
    }

    @Override
    public void dispose() {
        backgroundView.dispose();
        titleView.dispose();

        startButtonView.dispose();
        settingsButtonView.dispose();
        exitButtonView.dispose();
    }
}