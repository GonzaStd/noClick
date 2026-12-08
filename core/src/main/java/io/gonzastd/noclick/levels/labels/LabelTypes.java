package io.gonzastd.noclick.levels.labels;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public enum LabelTypes {
    TIMER(TimerText.class, Color.WHITE),
    OBJECTIVE(ObjectiveText.class, Color.ORANGE),
    INTERACT(InteractText.class, Color.WHITE)
    ;

    final Class<? extends TextLabel> labelClass;
    final Color color;

    LabelTypes(Class<? extends TextLabel> labelClass, Color color) {
        this.labelClass = labelClass;
        this.color = color;
    }

    public Label.LabelStyle createStyle() {
        return new Label.LabelStyle(new BitmapFont(), new Color(this.color));
    }

    public Class<? extends TextLabel> getTextLabelChildClass() {
        return this.labelClass;
    }
}
