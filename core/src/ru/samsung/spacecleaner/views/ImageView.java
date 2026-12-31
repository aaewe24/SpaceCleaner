package ru.samsung.spacecleaner.views;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class ImageView extends View {

    private Texture texture;

    public ImageView(float x, float y, String imagePath) {
        super(x, y);

        texture = new Texture(imagePath);

        width = texture.getWidth();
        height = texture.getHeight();
    }

    @Override
    public void draw(SpriteBatch batch) {
        batch.draw(texture, x, y, width, height);
    }

    @Override
    public void dispose() {
        texture.dispose();
    }
}