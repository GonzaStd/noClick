package io.gonzastd.noclick.noclick;

import com.badlogic.gdx.graphics.Color;

public final class DefeatScreen extends OutcomeScreen {
    public DefeatScreen(NoClickGame game, String message) {
        super(game, "DEFEAT", Color.RED, message);
    }
}
