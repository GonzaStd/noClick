package io.gonzastd.noclick.noclick.labels;

public class OutcomeNotificationText extends TextLabel {
    private final String text;

    public OutcomeNotificationText(String text) {
        this.text = text;
    }

    @Override
    public String getText() {
        return this.text;
    }
}
