package io.gonzastd.noclick.objects.global.devices;

import java.util.List;

public abstract class Device {
    String name;
    final List<Action> actions;

    public Device(String name, List<Action> actions) {
        this.name = name;
        this.actions = actions;
    }

    public String getName() {
        return this.name;
    }

    public List<Action> getActions() {
        return this.actions;
    }
}
