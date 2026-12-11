package io.gonzastd.noclick.objects.global.devices;

import java.util.Objects;
import java.util.Optional;

public record DeviceActionResult(String executionMessage, Optional<String> outcomeMessage) {
    public DeviceActionResult {
        Objects.requireNonNull(executionMessage);
        Objects.requireNonNull(outcomeMessage);
    }
}
