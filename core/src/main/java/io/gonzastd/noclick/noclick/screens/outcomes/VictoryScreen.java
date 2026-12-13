package io.gonzastd.noclick.noclick.screens.outcomes;

import com.badlogic.gdx.graphics.Color;
import io.gonzastd.noclick.noclick.NoClickGame;

public final class VictoryScreen extends OutcomeScreen {
    public VictoryScreen(NoClickGame game, String message) {
        super(game, "VICTORY", Color.GREEN, message);
    }
}
