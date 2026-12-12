package io.gonzastd.noclick.objects.global.radio;

import io.gonzastd.noclick.objects.global.ReadOnlyVector2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class RadioChannel {
    private final ReadOnlyVector2 jammerPosition;
    private final float signalRange;
    private final float jammingRange;
    private final List<RadioReceiver> receivers = new ArrayList<>();
    private final List<RadioTransmitter> transmitters = new ArrayList<>();
    private boolean jammed;

    public RadioChannel(ReadOnlyVector2 jammerPosition, float signalRange, float jammingRange) {
        this.jammerPosition = Objects.requireNonNull(jammerPosition);
        this.validateRange(signalRange);
        this.validateRange(jammingRange);
        this.signalRange = signalRange;
        this.jammingRange = jammingRange;
    }

    private void validateRange(float range) {
        if (range < 0f || !Float.isFinite(range)) {
            throw new IllegalArgumentException("Range must be a finite, non-negative value.");
        }
    }

    public void setJammed(boolean jammed) {
        this.jammed = jammed;
    }

    public void register(RadioReceiver receiver) {
        Objects.requireNonNull(receiver);
        if (!this.receivers.contains(receiver)) {
            this.receivers.add(receiver);
        }
    }

    public void unregister(RadioReceiver receiver) {
        this.receivers.remove(Objects.requireNonNull(receiver));
    }

    public void registerTransmitter(RadioTransmitter transmitter) {
        Objects.requireNonNull(transmitter);
        if (!this.transmitters.contains(transmitter)) {
            this.transmitters.add(transmitter);
        }
    }

    public void unregisterTransmitter(RadioTransmitter transmitter) {
        this.transmitters.remove(Objects.requireNonNull(transmitter));
    }

    public List<RadioTransmitter> getTransmittersInRange(ReadOnlyVector2 receiverPosition) {
        Objects.requireNonNull(receiverPosition);
        List<RadioTransmitter> inRange = new ArrayList<>();
        for (RadioTransmitter transmitter : this.transmitters) {
            ReadOnlyVector2 transmitterPosition = transmitter.getRadioPosition();
            if (transmitterPosition != null
                && this.isWithinRange(transmitterPosition, receiverPosition, this.signalRange)) {
                inRange.add(transmitter);
            }
        }
        return List.copyOf(inRange);
    }

    public boolean transmit(RadioSignal signal) {
        Objects.requireNonNull(signal);
        if (this.jammed && this.isWithinJammingRange(signal)) {
            return false;
        }

        for (RadioReceiver receiver : List.copyOf(this.receivers)) {
            if (this.isWithinSignalRange(signal, receiver.getRadioPosition())) {
                receiver.receive(signal);
            }
        }
        return true;
    }

    public boolean isWithinSignalRange(RadioSignal signal, ReadOnlyVector2 receiverPosition) {
        Objects.requireNonNull(receiverPosition);
        float sourceX = signal.requireFloat(RadioSignal.SOURCE_X);
        float sourceY = signal.requireFloat(RadioSignal.SOURCE_Y);
        return this.isWithinRange(sourceX, sourceY, receiverPosition, this.signalRange);
    }

    private boolean isWithinJammingRange(RadioSignal signal) {
        float deltaX = signal.requireFloat(RadioSignal.SOURCE_X) - this.jammerPosition.getX();
        float deltaY = signal.requireFloat(RadioSignal.SOURCE_Y) - this.jammerPosition.getY();
        return deltaX * deltaX + deltaY * deltaY <= this.jammingRange * this.jammingRange;
    }

    private boolean isWithinRange(
        ReadOnlyVector2 firstPosition,
        ReadOnlyVector2 secondPosition,
        float range
    ) {
        return this.isWithinRange(
            firstPosition.getX(),
            firstPosition.getY(),
            secondPosition,
            range
        );
    }

    private boolean isWithinRange(float sourceX, float sourceY, ReadOnlyVector2 receiverPosition, float range) {
        float deltaX = sourceX - receiverPosition.getX();
        float deltaY = sourceY - receiverPosition.getY();
        return deltaX * deltaX + deltaY * deltaY <= range * range;
    }
}
