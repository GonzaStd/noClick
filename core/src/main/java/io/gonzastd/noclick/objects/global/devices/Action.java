package io.gonzastd.noclick.objects.global.devices;

import io.gonzastd.noclick.objects.global.devices.behavior.Behavior;
import io.gonzastd.noclick.objects.global.devices.behavior.BehaviorResult;

import java.util.Objects;

public class Action {
    private final int keycode;
    private final String name;
    private final Behavior behavior;

    public Action(int keycode, String name, Behavior behavior) {
        this.keycode = keycode;
        this.name = Objects.requireNonNull(name);
        this.behavior = Objects.requireNonNull(behavior);
    }

    public int getKeycode() {
        return this.keycode;
    }

    public String getName() {
        return this.name;
    }

    public String getFixedMessage() {
        return "(" + this.behavior.getType() + ") " + this.name;
    }

    BehaviorResult run() {
        return this.behavior.execute();
    }

}
