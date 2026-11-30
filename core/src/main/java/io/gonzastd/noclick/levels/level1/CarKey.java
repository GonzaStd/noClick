package io.gonzastd.noclick.levels.level1;

import com.badlogic.gdx.math.Vector2;
import io.gonzastd.noclick.objects.global.ReadOnlyVector2;
import io.gonzastd.noclick.objects.types.Actionable;
import io.gonzastd.noclick.objects.types.Dependent;
import io.gonzastd.noclick.objects.types.Positionable;

public class CarKey implements Actionable, Positionable, Dependent {
    private final String keycode;
    private ReadOnlyVector2 position;
    private StaticCar car;

    private boolean isCarOpen = false;

    public CarKey(String keycode) {
        this.keycode = keycode;
    }

    public void pressOpen() {
        this.car.open(this.keycode, this.getCurrentPositionCopy());
        this.isCarOpen = true;
    }

    public void pressClose() {
        this.car.close(this.keycode, this.getCurrentPositionCopy());
        this.isCarOpen = false;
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
