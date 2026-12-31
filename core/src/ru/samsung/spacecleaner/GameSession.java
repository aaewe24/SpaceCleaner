
package ru.samsung.spacecleaner;

import java.util.ArrayList;

import com.badlogic.gdx.utils.TimeUtils;

import ru.samsung.spacecleaner.managers.MemoryManager;

public class GameSession {

    long nextTrashSpawnTime;
    long sessionStartTime;

    private long nextMedkitSpawnTime;

    private GameState state;
    private long pauseStartTime;

    private int score;
    private int bonusScore;
    int destructedTrashNumber;

    private boolean newRecord;

    public void startGame() {
        state = GameState.PLAYING;

        score = 0;
        bonusScore = 0;
        destructedTrashNumber = 0;
        newRecord = false;

        sessionStartTime = TimeUtils.millis();

        nextTrashSpawnTime = sessionStartTime + (long) (
                GameSettings.STARTING_TRASH_APPEARANCE_COOL_DOWN
                        * getTrashPeriodCoolDown()
        );

        nextMedkitSpawnTime = sessionStartTime
                + GameSettings.MEDKIT_SPAWN_COOLDOWN;
    }

    public boolean shouldSpawnTrash() {
        if (nextTrashSpawnTime <= TimeUtils.millis()) {
            nextTrashSpawnTime = TimeUtils.millis() + (long) (
                    GameSettings.STARTING_TRASH_APPEARANCE_COOL_DOWN
                            * getTrashPeriodCoolDown()
            );

            return true;
        }

        return false;
    }

    public boolean shouldSpawnMedkit(
            int livesLeft,
            boolean medkitExists
    ) {
        if (nextMedkitSpawnTime <= TimeUtils.millis()) {

            nextMedkitSpawnTime = TimeUtils.millis()
                    + GameSettings.MEDKIT_SPAWN_COOLDOWN;

            return livesLeft < GameSettings.MAX_SHIP_LIVES
                    && !medkitExists;
        }

        return false;
    }

    private float getTrashPeriodCoolDown() {
        return (float) Math.exp(
                -0.001 * (TimeUtils.millis() - sessionStartTime) / 1000
        );
    }

    public void pauseGame() {
        if (state != GameState.PLAYING) {
            return;
        }

        state = GameState.PAUSED;
        pauseStartTime = TimeUtils.millis();
    }

    public void resumeGame() {
        if (state != GameState.PAUSED) {
            return;
        }

        long pauseDuration = TimeUtils.millis() - pauseStartTime;

        sessionStartTime += pauseDuration;
        nextTrashSpawnTime += pauseDuration;
        nextMedkitSpawnTime += pauseDuration;

        state = GameState.PLAYING;
    }

    public GameState getState() {
        return state;
    }

    public void destructionRegistration() {
        destructedTrashNumber += 1;
    }

    public void bonusDestructionRegistration() {
        destructedTrashNumber += 1;
        bonusScore += GameSettings.BONUS_TRASH_EXTRA_SCORE;
    }

    public void updateScore() {
        score = (int) (TimeUtils.millis() - sessionStartTime) / 100
                + destructedTrashNumber * 100
                + bonusScore;
    }

    public int getScore() {
        return score;
    }

    public boolean isNewRecord() {
        return newRecord;
    }

    public void endGame() {
        updateScore();

        state = GameState.ENDED;

        ArrayList<Integer> recordsTable =
                MemoryManager.loadRecordsTable();

        if (recordsTable == null) {
            recordsTable = new ArrayList<>();
        }

        newRecord = recordsTable.isEmpty()
                || getScore() > recordsTable.get(0);

        int foundIdx = 0;

        for (; foundIdx < recordsTable.size(); foundIdx++) {
            if (recordsTable.get(foundIdx) < getScore()) {
                break;
            }
        }

        recordsTable.add(foundIdx, getScore());

        MemoryManager.saveTableOfRecords(recordsTable);
    }
}
