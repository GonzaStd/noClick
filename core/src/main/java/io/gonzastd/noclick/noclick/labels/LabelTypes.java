package io.gonzastd.noclick.noclick.labels;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.kotcrab.vis.ui.building.utilities.Alignment;
import io.gonzastd.noclick.noclick.assets.Fonts;

public enum LabelTypes {
    TIMER(
        TimerText.class,
        Color.WHITE,
        Alignment.TOP_LEFT,
        Fonts.DIGIT_NUMBERS.getFont(),
        false,
        10f,
        10f,
        10f,
        10f,
        false
    ),
    OBJECTIVE(ObjectiveText.class, Color.ORANGE, Alignment.TOP_LEFT, Fonts.DEFAULT_VERY_SMALL.getFont()),
    INTERACT(InteractText.class, Color.WHITE, Alignment.TOP_LEFT, Fonts.DEFAULT_VERY_SMALL.getFont()),
    SELECTED_DEVICE_TEXT(SelectedDeviceText.class, Color.WHITE, Alignment.BOTTOM_LEFT, Fonts.DEFAULT_VERY_SMALL.getFont()),
    NOTIFICATION(NotificationText.class, Color.WHITE, Alignment.TOP_RIGHT, Fonts.DEFAULT_MICRO.getFont(), true),
    OUTCOME_NOTIFICATION(OutcomeNotificationText.class, Color.CYAN, Alignment.TOP_RIGHT, Fonts.DEFAULT_MICRO.getFont(), true);

    private final Class<? extends TextLabel> labelClass;
    private final Color color;
    private final Alignment alignment;
    private final BitmapFont font;
    private final boolean isNotification;
    private final boolean hasBackground;
    private final float marginTop;
    private final float marginLeft;
    private final float marginBottom;
    private final float marginRight;

    LabelTypes(Class<? extends TextLabel> labelClass, Color color, Alignment alignment, BitmapFont font) {
        this(labelClass, color, alignment, font, true, 10f, 10f, 0f, 0f, false);
    }

    LabelTypes(
        Class<? extends TextLabel> labelClass,
        Color color,
        Alignment alignment,
        BitmapFont font,
        boolean isNotification
    ) {
        this(labelClass, color, alignment, font, true, 0f, 0f, 0f, 0f, isNotification);
    }

    LabelTypes(
        Class<? extends TextLabel> labelClass,
        Color color,
        Alignment alignment,
        BitmapFont font,
        boolean hasBackground,
        float marginTop,
        float marginLeft,
        float marginBottom,
        float marginRight,
        boolean isNotification
    ) {
        this.labelClass = labelClass;
        this.color = color;
        this.alignment = alignment;
        this.font = font;
        this.isNotification = isNotification;
        this.hasBackground = hasBackground;
        this.marginTop = marginTop;
        this.marginLeft = marginLeft;
        this.marginBottom = marginBottom;
        this.marginRight = marginRight;
    }

    public Label.LabelStyle createStyle(Drawable background) {
        Label.LabelStyle style = new Label.LabelStyle(this.font, new Color(this.color));
        style.background = this.hasBackground ? background : null;
        return style;
    }

    public Class<? extends TextLabel> getTextLabelChildClass() {
        return this.labelClass;
    }

    public Alignment getAlignment() {
        return this.alignment;
    }

    public boolean isNotification() {
        return this.isNotification;
    }

    public float getMarginTop() {
        return this.marginTop;
    }

    public float getMarginLeft() {
        return this.marginLeft;
    }

    public float getMarginBottom() {
        return this.marginBottom;
    }

    public float getMarginRight() {
        return this.marginRight;
    }
}
