package io.gonzastd.noclick.objects.global.radio;

import java.util.Objects;
import java.util.Map;

public record RadioSignal(String command, Map<String, Object> data) {
    public static final String OPEN = "OPEN";
    public static final String CLOSE = "CLOSE";
    public static final String KEYCODE = "keycode";
    public static final String SOURCE_X = "sourceX";
    public static final String SOURCE_Y = "sourceY";

    public RadioSignal {
        Objects.requireNonNull(command);
        data = Map.copyOf(Objects.requireNonNull(data));
    }

    public float requireFloat(String key) {
        Object value = this.requireValue(key);
        if (value instanceof Number number) {
            return number.floatValue();
        }
        throw new IllegalArgumentException("Radio signal field '" + key + "' must be numeric.");
    }

    public String requireString(String key) {
        Object value = this.requireValue(key);
        if (value instanceof String string) {
            return string;
        }
        throw new IllegalArgumentException("Radio signal field '" + key + "' must be a string.");
    }

    private Object requireValue(String key) {
        Objects.requireNonNull(key);
        Object value = this.data.get(key);
        if (value == null) {
            throw new IllegalArgumentException("Radio signal is missing required field '" + key + "'.");
        }
        return value;
    }
}
