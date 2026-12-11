package io.gonzastd.noclick.objects.global.devices.behavior;

import java.util.Objects;
import java.util.Optional;

public record BehaviorResult(ExecutionState state, Optional<String> outcomeMessage) {
    public BehaviorResult {
        Objects.requireNonNull(state);
        Objects.requireNonNull(outcomeMessage);
    }
}
