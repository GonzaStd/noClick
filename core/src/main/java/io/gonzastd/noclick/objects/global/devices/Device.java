package io.gonzastd.noclick.objects.global.devices;

import io.gonzastd.noclick.objects.global.devices.behavior.BehaviorResult;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public abstract class Device {
    private final String name;
    private final List<Action> actions;

    public Device(String name, List<Action> actions) {
        this.name = Objects.requireNonNull(name);
        this.actions = List.copyOf(actions);
    }

    public String getName() {
        return this.name;
    }

    public List<Action> getActions() {
        return this.actions;
    }

    public DeviceActionResult execute(Action action) {
        if (!this.actions.contains(action)) {
            throw new IllegalArgumentException("Action does not belong to this device.");
        }
        BehaviorResult result = action.run();
        String executionMessage = "(" + this.name + "): (" + result.state() + ") " + action.getName();
        Optional<String> outcomeMessage = Optional.empty();
        if (result.outcomeMessage().isPresent()) {
            outcomeMessage = Optional.of(
                "(" + this.name + "): " + result.outcomeMessage().get()
            );
        }
        return new DeviceActionResult(executionMessage, outcomeMessage);
    }

}
