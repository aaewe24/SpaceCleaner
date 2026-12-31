package ru.samsung.spacecleaner.screens;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.spacecleaner.GameResources;
import ru.samsung.spacecleaner.SpaceCleanerGame;
import ru.samsung.spacecleaner.managers.MemoryManager;
import ru.samsung.spacecleaner.views.ButtonView;
import ru.samsung.spacecleaner.views.ImageView;
import ru.samsung.spacecleaner.views.MovingBackgroundView;
import ru.samsung.spacecleaner.views.TextView;

public class SettingsScreen extends ScreenAdapter {

    SpaceCleanerGame spaceCleanerGame;

    private Screen returnScreen;

    MovingBackgroundView backgroundView;
    TextView titleTextView;
    ImageView blackoutImageView;
    ButtonView returnButton;

    TextView musicSettingView;
    TextView soundSettingView;
    TextView clearSettingView;

    public SettingsScreen(SpaceCleanerGame spaceCleanerGame) {
        this.spaceCleanerGame = spaceCleanerGame;

        backgroundView = new MovingBackgroundView(
                GameResources.BACKGROUND_IMG_PATH
        );

        titleTextView = new TextView(
                spaceCleanerGame.largeWhiteFont,
                256,
                956,
                "Settings"
        );

        blackoutImageView = new ImageView(
                85,
                365,
                GameResources.BLACKOUT_MIDDLE_IMG_PATH
        );

        musicSettingView = new TextView(
                spaceCleanerGame.commonWhiteFont,
                173,
                717,
                "music: " + translateStateToText(
                        spaceCleanerGame.audioManager.isMusicOn
                )
        );

        soundSettingView = new TextView(
                spaceCleanerGame.commonWhiteFont,
                173,
                658,
                "sound: " + translateStateToText(
                        spaceCleanerGame.audioManager.isSoundOn
                )
        );

        clearSettingView = new TextView(
                spaceCleanerGame.commonWhiteFont,
                173,
                599,
                "clear records"
        );

        returnButton = new ButtonView(
                280,
                447,
                160,
                70,
                spaceCleanerGame.commonBlackFont,
                GameResources.BUTTON_SHORT_BG_IMG_PATH,
                "return"
        );
    }

    public void setReturnScreen(Screen returnScreen) {
        this.returnScreen = returnScreen;
    }

    @Override
    public void show() {
        musicSettingView.setText(
                "music: " + translateStateToText(
                        MemoryManager.loadIsMusicOn()
                )
        );

        soundSettingView.setText(
                "sound: " + translateStateToText(
                        MemoryManager.loadIsSoundOn()
                )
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
        titleTextView.draw(spaceCleanerGame.batch);
        blackoutImageView.draw(spaceCleanerGame.batch);

        returnButton.draw(spaceCleanerGame.batch);
        musicSettingView.draw(spaceCleanerGame.batch);
        soundSettingView.draw(spaceCleanerGame.batch);
        clearSettingView.draw(spaceCleanerGame.batch);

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

            if (returnButton.isHit(
                    spaceCleanerGame.touch.x,
                    spaceCleanerGame.touch.y
            )) {
                if (returnScreen != null) {
                    spaceCleanerGame.setScreen(returnScreen);
                } else {
                    spaceCleanerGame.setScreen(
                            spaceCleanerGame.menuScreen
                    );
                }
            }

            if (clearSettingView.isHit(
                    spaceCleanerGame.touch.x,
                    spaceCleanerGame.touch.y
            )) {
                MemoryManager.saveTableOfRecords(new ArrayList<>());

                clearSettingView.setText(
                        "clear records (cleared)"
                );
            }

            if (musicSettingView.isHit(
                    spaceCleanerGame.touch.x,
                    spaceCleanerGame.touch.y
            )) {
                MemoryManager.saveMusicSettings(
                        !MemoryManager.loadIsMusicOn()
                );

                musicSettingView.setText(
                        "music: " + translateStateToText(
                                MemoryManager.loadIsMusicOn()
                        )
                );

                spaceCleanerGame.audioManager.updateMusicFlag();
            }

            if (soundSettingView.isHit(
                    spaceCleanerGame.touch.x,
                    spaceCleanerGame.touch.y
            )) {
                MemoryManager.saveSoundSettings(
                        !MemoryManager.loadIsSoundOn()
                );

                soundSettingView.setText(
                        "sound: " + translateStateToText(
                                MemoryManager.loadIsSoundOn()
                        )
                );

                spaceCleanerGame.audioManager.updateSoundFlag();
            }
        }
    }

    private String translateStateToText(boolean state) {
        return state ? "ON" : "OFF";
    }

    @Override
    public void dispose() {
        backgroundView.dispose();
        blackoutImageView.dispose();
        returnButton.dispose();
    }
}