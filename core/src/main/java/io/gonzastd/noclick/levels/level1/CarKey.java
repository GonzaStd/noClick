package io.gonzastd.noclick.levels.level1;

import com.badlogic.gdx.math.Vector2;
import io.gonzastd.noclick.objects.global.ReadOnlyVector2;
import io.gonzastd.noclick.objects.global.radio.RadioChannel;
import io.gonzastd.noclick.objects.global.radio.RadioSignal;
import io.gonzastd.noclick.objects.global.radio.RadioTransmitter;
import io.gonzastd.noclick.objects.types.Actionable;
import io.gonzastd.noclick.objects.types.Dependent;
import io.gonzastd.noclick.objects.types.Positionable;

import java.util.Map;
import java.util.Objects;

public class CarKey implements Actionable, Positionable, Dependent, RadioTransmitter {
    private final String keycode;
    private final RadioChannel radioChannel;
    private ReadOnlyVector2 position;
    private StaticCar car;

    private boolean isCarOpen = false;

    public CarKey(String keycode, RadioChannel radioChannel) {
        this.keycode = Objects.requireNonNull(keycode);
        this.radioChannel = Objects.requireNonNull(radioChannel);
    }

    public void pressOpen() {
        if (this.transmit(RadioSignal.OPEN)) {
            this.isCarOpen = true;
        } else {
            System.out.println(this.car.getPlate() + " tried to open and failed");
        }
    }

    public void pressClose() {
        if (this.transmit(RadioSignal.CLOSE)) {
            this.isCarOpen = false;
        } else {
            System.out.println(this.car.getPlate() + " tried to close and failed");
        }
    }

    private boolean transmit(String command) {
        Vector2 position = this.getCurrentPositionCopy();
        RadioSignal signal = new RadioSignal(
            command,
            Map.of(
                RadioSignal.KEYCODE, this.keycode,
                RadioSignal.SOURCE_X, position.x,
                RadioSignal.SOURCE_Y, position.y
            )
        );
        return this.radioChannel.transmit(signal);
    }

    @Override
    public void setPosition(Vector2 position) {
    }

    @Override
    public void setPosition(ReadOnlyVector2 holderCenter) {
        // This sets a virtual position that in fact is the center of the holder
        this.position = holderCenter;
    }

    @Override
    public boolean isActionTogglable() {
        return true;
    }

    @Override
    public void action() {
        // toggle
        if (this.isCarOpen) {
            this.pressClose();
        } else {
            this.pressOpen();
        }
    }

    @Override
    public Vector2 getCurrentPositionCopy() {
        return this.position.cpy();
    }

    @Override
    public ReadOnlyVector2 getSyncedReadOnlyPosition() {
        return this.position;
    }

    @Override
    public String getKey() {
        return this.keycode;
    }

    @Override
    public ReadOnlyVector2 getRadioPosition() {
        return this.position;
    }

    @Override
    public Vector2 getCenterCopy() {
        return null;
    }

    @Override
    public ReadOnlyVector2 getSyncedReadOnlyCenter() {
        return null;
    }

    @Override
    public void setDependency(Object dependency) {
        if (dependency instanceof StaticCar) {
            this.car = (StaticCar) dependency;
        } else {
            throw new IllegalArgumentException("Dependency should be a " + StaticCar.class.getName() + " instead of: "
                + dependency.getClass());
        }
    }
}
