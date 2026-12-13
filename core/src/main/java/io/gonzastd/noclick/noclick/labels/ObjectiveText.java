package io.gonzastd.noclick.noclick.labels;

public class ObjectiveText extends TextLabel {
    int number;
    String message;

    public ObjectiveText(int number, String message) {
        if (number < 1) {
            throw new IllegalArgumentException("number should be natural");
        }
        this.number = number;
        this.message = message;
    }

    @Override
    public String getText() {
        return " " + this.number + ") " + this.message;
    }
}
