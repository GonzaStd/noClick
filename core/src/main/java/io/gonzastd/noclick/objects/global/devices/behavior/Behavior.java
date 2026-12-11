package io.gonzastd.noclick.objects.global.devices.behavior;

public abstract class Behavior {
    private final String type;

    public Behavior(Class<? extends Behavior> child) {
        this.type = child.getSimpleName();
    }

    public abstract BehaviorResult execute();

    public String getType() {
        return this.type;
    }
}
