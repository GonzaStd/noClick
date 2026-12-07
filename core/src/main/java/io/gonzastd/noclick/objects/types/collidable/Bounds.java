package io.gonzastd.noclick.objects.types.collidable;

import com.badlogic.gdx.math.Polygon;

public class Bounds {
    private final Polygon polygon;

    public Bounds(final float width, final float height) {
        this.polygon = new Polygon(
            new float[] {
                0, 0,
                width, 0,
                width, height,
                0, height
            }
        );
    }

    public Bounds(final float[] vertices) {
        this.polygon = new Polygon(vertices);
    }

    public Polygon getPolygon() {
        return this.polygon;
    }
}
