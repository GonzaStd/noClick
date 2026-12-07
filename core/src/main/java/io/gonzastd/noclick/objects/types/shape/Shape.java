package io.gonzastd.noclick.objects.types.shape;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Shape2D;
import io.gonzastd.noclick.objects.types.Drawable;

public abstract class Shape implements Drawable {
    Texture texture;

    public void dispose() {
        if (this.texture == null) throw new IllegalStateException("texture shouldn't be null");
        this.texture.dispose();
    }

    static Texture buildColoredPixelTexture(Color color) {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(color);
        pixmap.fill();
        Texture pixelTexture = new Texture(pixmap);
        pixmap.dispose();
        return pixelTexture;
    }

    static Texture buildFilledCircleTexture(float radius) {
        Pixmap pixmap = new Pixmap((int)(radius * 2), (int)(radius * 2), Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.WHITE);
        pixmap.fillCircle((int) radius, (int) radius, (int) radius);
        Texture circleTexture = new Texture(pixmap);
        pixmap.dispose();

        return circleTexture;
    }

    public abstract Shape2D getShape2D();
}
