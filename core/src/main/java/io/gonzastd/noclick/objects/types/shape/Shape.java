package io.gonzastd.noclick.objects.types.shape;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Shape2D;
import io.gonzastd.noclick.objects.types.Drawable;

public abstract class Shape implements Drawable {
    TextureRegion texture;

    public abstract Shape2D getShape2D();
}
