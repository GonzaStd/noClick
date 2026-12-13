package io.gonzastd.noclick.noclick;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import io.gonzastd.noclick.levels.Level;

public class GameScreen implements Screen {

    private final Level currentLevel;
    private final NoClickGame game;
    private boolean isMusicPausedByApp = false;

    public GameScreen(Level level, NoClickGame game) {
        this.currentLevel = level;
        this.game = game;
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(null); // Clean last input processor
        this.currentLevel.initialize();
    }

    @Override
    public void render(float delta) {
        this.currentLevel.update(delta);
        this.currentLevel.render();
        this.currentLevel.getOutcome().ifPresent(outcome ->
            this.game.showOutcome(outcome, this.currentLevel.getOutcomeMessage())
        );
    }

    public void showExitConfirmation() {
        this.currentLevel.showExitConfirmation(this.game::returnToMenu);
    }

    @Override
    public void resize(int width, int height) {
        this.currentLevel.resize(width, height);
    }

    @Override
    public void pause() {
        if (this.currentLevel.backgroundMusic != null && this.currentLevel.backgroundMusic.isPlaying()) {
            this.currentLevel.backgroundMusic.pause();
            this.isMusicPausedByApp = true;
        }
    }

    @Override
    public void resume() {
        if (this.currentLevel.backgroundMusic != null && this.isMusicPausedByApp) {
            this.currentLevel.backgroundMusic.play();
            this.isMusicPausedByApp = false;
        }
    }

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void dispose() {
        this.currentLevel.dispose();
    }
}
