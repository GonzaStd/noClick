package io.gonzastd.noclick.levels.labels;

public enum LabelTypes {
    OBJECTIVE(ObjectiveText.class),
    INTERACT(InteractText.class),
    TIMER(TimerText.class);

    final Class<? extends TextLabel> labelClass;

    LabelTypes(Class<? extends TextLabel> labelClass) {
        this.labelClass = labelClass;
    }

    public Class<? extends TextLabel> getLabelClass() {
        return this.labelClass;
    }
}
