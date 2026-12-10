package io.gonzastd.noclick.objects.types.shape;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Shape2D;
import com.badlogic.gdx.math.Vector2;
import io.gonzastd.noclick.noclick.assets.Textures;

public class Polygon extends Shape {
    private final com.badlogic.gdx.math.Polygon polygon;

    public Polygon(float[] vertices, Textures coloredPixelTexture) {
        this.polygon = new com.badlogic.gdx.math.Polygon(vertices);
        TextureRegion textureRegion = coloredPixelTexture.getRegion();
        if (textureRegion.getRegionWidth() == 1 && textureRegion.getRegionHeight() == 1) {
            this.texture = textureRegion;
        } else {
            throw new IllegalArgumentException("texture should be a pixel (1x1)");
        }
    }
    @Override
    public void draw(SpriteBatch batch) {
        float[] vertices = this.polygon.getTransformedVertices();
        int count = vertices.length;

        batch.setColor(Color.WHITE);
        // "vibecoded" because I don't know the math for this and I can't spend time learning it.
        for (int i = 0; i < count; i += 2) {
            int next = (i + 2) % count;

            float x1 = vertices[i];
            float y1 = vertices[i + 1];

            float x2 = vertices[next];
            float y2 = vertices[next + 1];

            float dx = x2 - x1;
            float dy = y2 - y1;

            float length = (float) Math.sqrt(dx * dx + dy * dy);
            float angle = (float) Math.toDegrees(Math.atan2(dy, dx));

            batch.draw(
                this.texture,
                x1, y1,
                0, 0,
                length, 1f,
                1f, 1f,
                angle
            );
        }
    }

    @Override
    public void setPosition(float x, float y) {
        this.polygon.setPosition(x, y);
    }

    @Override
    public Vector2 getCurrentPositionCopy() {
        return new Vector2(this.polygon.getX(), this.polygon.getY());
    }

    @Override
    public Shape2D getShape2D() {
        return this.polygon;
    }
}
