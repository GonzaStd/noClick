package io.gonzastd.noclick.noclick.assets;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

public enum TextureRegions {
    EYE(Textures.CONTEXT_ICONS, 0, 0, 14, 14),
    USE_HAND(Textures.CONTEXT_ICONS, 0, 14, 14, 14),
    INTERACT_HAND(Textures.CONTEXT_ICONS, 0, 28, 14, 14),
    CLOSE_PADLOCK(Textures.CONTEXT_ICONS, 0, 42, 14, 14),
    OPEN_PADLOCK(Textures.CONTEXT_ICONS, 0, 56, 14, 14);

    private final Textures texture;
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    TextureRegions(Textures texture, int x, int y, int width, int height) {
        this.texture = texture;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public TextureRegion getRegion() {
        return this.texture.getRegion(this.x, this.y, this.width, this.height);
    }
}
