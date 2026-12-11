package io.gonzastd.noclick.objects.global.devices.behavior;

import java.util.Optional;

public abstract class Pulse extends Behavior {

    protected Pulse() {
        super(Pulse.class);
    }

    @Override
    public BehaviorResult execute() {
        return new BehaviorResult(ExecutionState.ACTIVATED, this.onActivation());
    }

    protected abstract Optional<String> onActivation();
}
