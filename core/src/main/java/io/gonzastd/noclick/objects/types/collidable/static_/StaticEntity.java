package io.gonzastd.noclick.objects.types.collidable.static_;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.gonzastd.noclick.objects.types.collidable.Collidable;
import io.gonzastd.noclick.objects.attributes.Facing;

public class StaticEntity extends Collidable {
    protected Facing facing;

    public StaticEntity(
        float startX,
        float startY,
        float spriteWidth,
        float spriteHeight,
        float boxWidth,
        float boxHeight,
        Facing facing
    ) {
        super(
            startX,
            startY,
            spriteWidth,
            spriteHeight,
            boxWidth,
            boxHeight
        );
        this.facing = facing;

    }

    public Facing getFacing() {
        return this.facing;
    }

    protected void checkAndApplyFacingFlip(Sprite... sprites) {
        if (this.facing == Facing.LEFT) {
            for (Sprite sprite : sprites) {
                sprite.flip(true, false);
            }
        }
    }

    protected void syncSpritePosition(Sprite... sprites) {
        for (Sprite sprite : sprites) {
            sprite.setPosition(this.getCurrentPositionCopy().x, this.getCurrentPositionCopy().y);
        }
    }


    @Override
    public void draw(SpriteBatch batch) {

    }

    @Override
    public void dispose() {

    }
}
