package io.gonzastd.noclick.objects.types.shape;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Shape2D;
import com.badlogic.gdx.math.Vector2;

public class Circle extends Shape {
    private final com.badlogic.gdx.math.Circle circle;
    private final Color color;

    public Circle(Vector2 position, float radius, Color color, Texture texture) {
        this.circle = new com.badlogic.gdx.math.Circle(position, radius);
        this.color = color;
        this.texture = texture;
    }
    @Override
    public void draw(SpriteBatch batch) {
        float radius = this.circle.radius;

        batch.setColor(this.color);
        batch.draw(this.texture, this.circle.x - radius, this.circle.y - radius, radius * 2, radius * 2);
        batch.setColor(Color.WHITE);
    }

    @Override
    public void setPosition(float x, float y) {
        this.circle.setPosition(x, y);
    }

    @Override
    public Vector2 getCurrentPositionCopy() {
        return new Vector2(this.circle.x, this.circle.y);
    }

    @Override
    public Shape2D getShape2D() {
        return this.circle;
    }

    @Override
    public void dispose() {

    }
}
