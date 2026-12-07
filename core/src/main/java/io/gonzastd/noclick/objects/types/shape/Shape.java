package io.gonzastd.noclick.objects.types.shape;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Shape2D;
import io.gonzastd.noclick.objects.types.Drawable;

public abstract class Shape implements Drawable {
    Texture texture;

    public static Texture buildColoredPixelTexture(Color color) {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(color);
        pixmap.fill();
        Texture pixelTexture = new Texture(pixmap);
        pixmap.dispose();
        return pixelTexture;
    }

    public static Texture buildFilledCircleTexture(float radius) {
        Pixmap pixmap = new Pixmap((int)(radius * 2), (int)(radius * 2), Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.WHITE);
        pixmap.fillCircle((int) radius, (int) radius, (int) radius);
        Texture circleTexture = new Texture(pixmap);
        pixmap.dispose();

        return circleTexture;
    }

    public abstract Shape2D getShape2D();
}
