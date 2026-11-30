package io.gonzastd.noclick.objects.types;

import com.badlogic.gdx.math.Vector2;
import io.gonzastd.noclick.objects.global.ReadOnlyVector2;

public interface Positionable {
    void setPosition(Vector2 position);
    void setPosition(ReadOnlyVector2 position);
    Vector2 getCurrentPositionCopy();
    ReadOnlyVector2 getSyncedReadOnlyPosition();
    Vector2 getCenterCopy();
    ReadOnlyVector2 getSyncedReadOnlyCenter();
}
