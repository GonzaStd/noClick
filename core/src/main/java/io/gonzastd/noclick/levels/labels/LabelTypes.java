package io.gonzastd.noclick.levels.labels;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public enum LabelTypes {
    TIMER(TimerText.class, new BitmapFont(), Color.WHITE),
    OBJECTIVE(ObjectiveText.class, new BitmapFont(), Color.ORANGE),
    INTERACT(InteractText.class, new BitmapFont(), Color.WHITE)
    ;

    final Class<? extends TextLabel> labelClass;
    final Label.LabelStyle style;

    LabelTypes(Class<? extends TextLabel> labelClass, BitmapFont font, Color color) {
        this.labelClass = labelClass;
        this.style = new Label.LabelStyle(font, color);
    }

    public Label.LabelStyle getStyle() {
        return this.style;
    }

    public Class<? extends TextLabel> getTextLabelChildClass() {
        return this.labelClass;
    }
}
