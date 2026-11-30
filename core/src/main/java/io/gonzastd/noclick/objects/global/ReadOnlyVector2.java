package io.gonzastd.noclick.objects.global;

import com.badlogic.gdx.math.Vector2;

public class ReadOnlyVector2 {
    private final Vector2 original;

    public ReadOnlyVector2(Vector2 original) {
        this.original = original;
    }

    public float getX() { return this.original.x; }
    public float getY() { return this.original.y; }

    public Vector2 cpy() {
        return this.original.cpy();
    }


}
