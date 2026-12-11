package io.gonzastd.noclick.noclick.labels;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.kotcrab.vis.ui.building.utilities.Alignment;
import io.gonzastd.noclick.noclick.assets.Fonts;

public enum LabelTypes {
    TIMER(TimerText.class, Color.WHITE, Alignment.TOP_LEFT, Fonts.DIGIT_NUMBERS.getFont()),
    OBJECTIVE(ObjectiveText.class, Color.ORANGE, Alignment.TOP_LEFT, Fonts.DEFAULT_VERY_SMALL.getFont()),
    INTERACT(InteractText.class, Color.WHITE, Alignment.TOP_LEFT, Fonts.DEFAULT_VERY_SMALL.getFont()),
    SELECTED_DEVICE_TEXT(SelectedDeviceText.class, Color.WHITE, Alignment.BOTTOM_LEFT, Fonts.DEFAULT_VERY_SMALL.getFont());

    final Class<? extends TextLabel> labelClass;
    final Color color;
    final Alignment alignment;
    final BitmapFont font;

    LabelTypes(Class<? extends TextLabel> labelClass, Color color, Alignment alignment, BitmapFont font) {
        this.labelClass = labelClass;
        this.color = color;
        this.alignment = alignment;
        this.font = font;
    }

    public Label.LabelStyle createStyle() {
        return new Label.LabelStyle(this.font, new Color(this.color));
    }

    public Class<? extends TextLabel> getTextLabelChildClass() {
        return this.labelClass;
    }

    public Alignment getAlignment() {
        return this.alignment;
    }
}
