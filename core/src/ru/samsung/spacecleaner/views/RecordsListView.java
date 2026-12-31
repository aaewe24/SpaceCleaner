package ru.samsung.spacecleaner.views;

import java.util.ArrayList;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

import ru.samsung.spacecleaner.GameSettings;

public class RecordsListView extends TextView {

    public RecordsListView(BitmapFont font, float y) {
        super(font, 0, y, "");
    }

    public void setRecords(ArrayList<Integer> recordsList) {
        text = "";

        int countOfRows = Math.min(recordsList.size(), 5);

        for (int i = 0; i < countOfRows; i++) {
            text += (i + 1) + ". - " + recordsList.get(i) + "\n";
        }

        GlyphLayout glyphLayout = new GlyphLayout(font, text);

        width = glyphLayout.width;
        height = glyphLayout.height;

        x = (GameSettings.SCREEN_WIDTH - glyphLayout.width) / 2;
    }
}