package ru.samsung.spacecleaner;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Box2D;
import com.badlogic.gdx.physics.box2d.World;

import ru.samsung.spacecleaner.managers.AudioManager;
import ru.samsung.spacecleaner.managers.ContactManager;
import ru.samsung.spacecleaner.screens.GameScreen;
import ru.samsung.spacecleaner.screens.MenuScreen;
import ru.samsung.spacecleaner.screens.SettingsScreen;

public class SpaceCleanerGame extends Game {

	public SpriteBatch batch;
	public OrthographicCamera camera;

	public GameScreen gameScreen;
	public MenuScreen menuScreen;
	public SettingsScreen settingsScreen;

	public World world;

	public Vector3 touch;

	public BitmapFont commonWhiteFont;
	public BitmapFont largeWhiteFont;
	public BitmapFont commonBlackFont;

	public AudioManager audioManager;

	private ContactManager contactManager;

	float accumulator = 0;

	@Override
	public void create() {
		Box2D.init();

		world = new World(new Vector2(0, 0), true);
		contactManager = new ContactManager(world);

		batch = new SpriteBatch();

		camera = new OrthographicCamera();
		camera.setToOrtho(
				false,
				GameSettings.SCREEN_WIDTH,
				GameSettings.SCREEN_HEIGHT
		);

		commonWhiteFont = FontBuilder.generate(
				24,
				Color.WHITE,
				GameResources.FONT_PATH
		);

		largeWhiteFont = FontBuilder.generate(
				48,
				Color.WHITE,
				GameResources.FONT_PATH
		);

		commonBlackFont = FontBuilder.generate(
				24,
				Color.BLACK,
				GameResources.FONT_PATH
		);

		audioManager = new AudioManager();

		gameScreen = new GameScreen(this);
		menuScreen = new MenuScreen(this);
		settingsScreen = new SettingsScreen(this);

		setScreen(menuScreen);
	}

	public void stepWorld() {
		float delta = Gdx.graphics.getDeltaTime();
		accumulator += delta;

		if (accumulator >= GameSettings.STEP_TIME) {
			accumulator -= GameSettings.STEP_TIME;

			world.step(
					GameSettings.STEP_TIME,
					GameSettings.VELOCITY_ITERATIONS,
					GameSettings.POSITION_ITERATIONS
			);
		}
	}

	@Override
	public void dispose() {
		super.dispose();

		if (gameScreen != null) {
			gameScreen.dispose();
		}

		if (menuScreen != null) {
			menuScreen.dispose();
		}

		if (settingsScreen != null) {
			settingsScreen.dispose();
		}

		if (audioManager != null) {
			audioManager.dispose();
		}

		if (commonWhiteFont != null) {
			commonWhiteFont.dispose();
		}

		if (largeWhiteFont != null) {
			largeWhiteFont.dispose();
		}

		if (commonBlackFont != null) {
			commonBlackFont.dispose();
		}

		if (batch != null) {
			batch.dispose();
		}

		if (world != null) {
			world.dispose();
		}
	}
}