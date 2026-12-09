package io.gonzastd.noclick.levels.labels;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.kotcrab.vis.ui.building.utilities.Alignment;

public enum LabelTypes {
    TIMER(TimerText.class, Color.WHITE, Alignment.TOP_LEFT),
    OBJECTIVE(ObjectiveText.class, Color.ORANGE, Alignment.TOP_LEFT),
    INTERACT(InteractText.class, Color.WHITE, Alignment.TOP_LEFT),
    SELECTED_DEVICE_TEXT(SelectedDeviceText.class, Color.WHITE, Alignment.BOTTOM_LEFT);

    final Class<? extends TextLabel> labelClass;
    final Color color;
    final Alignment alignment;

    LabelTypes(Class<? extends TextLabel> labelClass, Color color, Alignment alignment) {
        this.labelClass = labelClass;
        this.color = color;
        this.alignment = alignment;
    }

    public Label.LabelStyle createStyle() {
        return new Label.LabelStyle(new BitmapFont(), new Color(this.color));
    }

    public Class<? extends TextLabel> getTextLabelChildClass() {
        return this.labelClass;
    }

    public Alignment getAlignment() {
        return this.alignment;
    }
}
