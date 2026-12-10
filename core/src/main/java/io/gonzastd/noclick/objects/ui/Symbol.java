package io.gonzastd.noclick.objects.ui;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import io.gonzastd.noclick.noclick.assets.TextureRegions;
import io.gonzastd.noclick.objects.types.Drawable;
import io.gonzastd.noclick.objects.types.Timerizable;

public class Symbol extends Timerizable implements Drawable {
    private final Sprite sprite;
    private Vector2 position;

    public Symbol(TextureRegions textureRegion, float x, float y) {
        this.sprite = new Sprite(textureRegion.getRegion());
        this.sprite.setPosition(x, y);
    }
    @Override
    public void draw(SpriteBatch batch) {
        this.sprite.draw(batch);
    }

    @Override
    public void setPosition(float x, float y) {
        this.position = new Vector2(x, y);
    }

    @Override
    public Vector2 getCurrentPositionCopy() {
        return this.position.cpy();
    }

}
