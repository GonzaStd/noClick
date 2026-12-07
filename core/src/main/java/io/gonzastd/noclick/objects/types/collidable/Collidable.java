package io.gonzastd.noclick.objects.types.collidable;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Disposable;
import io.gonzastd.noclick.objects.global.ReadOnlyVector2;
import io.gonzastd.noclick.objects.types.Drawable;
import io.gonzastd.noclick.objects.types.Positionable;

public abstract class Collidable implements Drawable, Disposable, Positionable {
    protected float spriteWidth;
    protected float spriteHeight;

    private final Rectangle bounds;
    private final Vector2 position;
    private final Vector2 center;

    private final float boundsOffsetX;
    private final float boundsOffsetY;


    public Collidable(
        float startX, float startY,
        final float spriteWidth, final float spriteHeight,
        final float boxWidth, final float boxHeight) {

        this.spriteWidth = spriteWidth;
        this.spriteHeight = spriteHeight;
        this.position = new Vector2(startX, startY);

        this.boundsOffsetX = (spriteWidth - boxWidth) / 2f;
        this.boundsOffsetY = 0f; // sprite base = bounds base

        this.bounds = new Rectangle(
            startX + this.boundsOffsetX,
            startY + this.boundsOffsetY,
            boxWidth,
            boxHeight
        );
        this.center = new Vector2();
        this.bounds.getCenter(this.center);
    }

    public Rectangle getBounds() {
        return this.bounds;
    }

    public void setPosition(float x, float y) {
        this.position.set(x, y);
        this.bounds.setPosition(x + this.boundsOffsetX, y + this.boundsOffsetY);
        this.bounds.getCenter(this.center);
    }

    public Vector2 getCurrentPositionCopy() {
        return this.position.cpy();
    }

    public ReadOnlyVector2 getSyncedReadOnlyPosition() {
        return new ReadOnlyVector2(this.position);
    }

    @Override
    public Vector2 getCenterCopy() {
        return this.center.cpy();
    }

    @Override
    public ReadOnlyVector2 getSyncedReadOnlyCenter() {
        return new ReadOnlyVector2(this.center);
    }

    public abstract void draw(SpriteBatch batch);

    public void setPosition(Vector2 position){
    }

    public void setPosition(ReadOnlyVector2 position){
    }
}
