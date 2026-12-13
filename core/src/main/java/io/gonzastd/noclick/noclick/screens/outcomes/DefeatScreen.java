package io.gonzastd.noclick.noclick.screens.outcomes;

import com.badlogic.gdx.graphics.Color;
import io.gonzastd.noclick.noclick.NoClickGame;

public final class DefeatScreen extends OutcomeScreen {
    public DefeatScreen(NoClickGame game, String message) {
        super(game, "DEFEAT", Color.RED, message);
    }
}
