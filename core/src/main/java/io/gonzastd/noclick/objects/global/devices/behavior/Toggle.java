package io.gonzastd.noclick.objects.global.devices.behavior;

import java.util.Optional;

public abstract class Toggle extends Behavior{
    private boolean active;

    protected Toggle() {
        super(Toggle.class);
        this.active = false;
    }

    @Override
    public BehaviorResult execute() {
        if (this.active) {
            Optional<String> outcomeMessage = this.onDeactivation();
            this.active = false;
            return new BehaviorResult(ExecutionState.DEACTIVATED, outcomeMessage);
        }

        Optional<String> outcomeMessage = this.onActivation();
        this.active = true;
        return new BehaviorResult(ExecutionState.ACTIVATED, outcomeMessage);
    }

    public boolean isActive() {
        return this.active;
    }

    protected abstract Optional<String> onActivation();

    protected abstract Optional<String> onDeactivation();
}
