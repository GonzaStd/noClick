package io.gonzastd.noclick.noclick.labels;

public class NotificationText extends TextLabel {
    private final String text;

    public NotificationText(String text) {
        this.text = text;
    }

    @Override
    public String getText() {
        return this.text;
    }
}
