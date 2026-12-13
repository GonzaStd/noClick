package io.gonzastd.noclick.noclick;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import io.gonzastd.noclick.levels.Level;
import io.gonzastd.noclick.levels.LevelFactory;
import io.gonzastd.noclick.noclick.assets.Fonts;
import io.gonzastd.noclick.noclick.assets.Textures;
import io.gonzastd.noclick.noclick.screens.MenuScreen;
import io.gonzastd.noclick.noclick.screens.options.OptionsScreen;
import io.gonzastd.noclick.noclick.screens.outcomes.DefeatScreen;
import io.gonzastd.noclick.noclick.screens.outcomes.VictoryScreen;

public class NoClickGame extends Game {
    private int lastLevelNumber = 0;
    private Screen lastScreen = null;
    @Override
    public void create() {
        this.setScreen(new MenuScreen(this));
    }

    public void startLevel(int levelNumber) {
        int levelIndex = levelNumber - 1;
        LevelFactory[] levels = LevelFactory.values();
        LevelFactory level;

        if (Utilities.isInClosedInterval(levelIndex, 0, levels.length - 1))
            level = levels[levelIndex];
        else {
            throw new IllegalArgumentException("Invalid level index: " + levelIndex
                + " (level number " + levelNumber + ")");
        }

        this.lastLevelNumber = levelNumber;
        Screen previousScreen = this.getScreen();
        Screen previousLevelScreen = this.lastScreen;
        Level currentLevel = level.create();
        GameScreen nextScreen = new GameScreen(currentLevel, this);
        this.setScreen(nextScreen);
        if (previousScreen != null) {
            previousScreen.dispose();
        }
        if (previousLevelScreen != null && previousLevelScreen != previousScreen) {
            previousLevelScreen.dispose();
        }
        this.lastScreen = nextScreen;
    }

    public void continueLastLevel() {
        if (this.lastLevelNumber > 0) {
            this.startLevel(this.lastLevelNumber);
        }
    }

    public void returnToMenu() {
        Screen currentScreen = this.getScreen();
        if (!(currentScreen instanceof  MenuScreen) ) {
            this.setScreen(new MenuScreen(this));
            currentScreen.dispose();
            if (this.lastScreen != null && this.lastScreen != currentScreen) {
                this.lastScreen.dispose();
            }
            this.lastScreen = null;
        }
    }

    public void openOptions() {
        Screen previousScreen = this.getScreen();
        this.setScreen(new OptionsScreen(this));
        if (previousScreen != null) {
            previousScreen.dispose();
        }
    }

    void showOutcome(Level.Outcome outcome, String message) {
        Screen outcomeScreen = switch (outcome) {
            case DEFEAT -> new DefeatScreen(this, message);
            case VICTORY -> new VictoryScreen(this, message);
        };
        this.setScreen(outcomeScreen);
    }


    @Override
    public void render() {
        super.render(); // Game.render() calls screen.render()

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Screen currentScreen = this.getScreen();
            if (currentScreen instanceof GameScreen gameScreen) {
                gameScreen.showExitConfirmation();
            } else {
                this.returnToMenu();
            }
        }
    }

    @Override
    public void dispose() {
        Screen currentScreen = this.getScreen();
        if (currentScreen != null) {
            currentScreen.dispose();
        }
        if (this.lastScreen != null && this.lastScreen != currentScreen) {
            this.lastScreen.dispose();
        }
        Fonts.disposeAll();
        Textures.disposeAll();
    }
}
