package io.gonzastd.noclick.noclick.assets;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import io.gonzastd.noclick.objects.global.StaticCar;

import java.util.Objects;
import java.util.function.Supplier;

public enum Textures {
    CHARACTER_SPRITESHEET_PLAYER("sprites/character_player_16x16.png"),
    CHARACTER_SPRITESHEET_NPC("sprites/character_npc_16x16.png"),
    CAR_BODY("sprites/car/car_right_body_grayscale.png"),
    CAR_DETAILS("sprites/car/car_right_details.png"),
    CONTEXT_ICONS("ui/context_icons.png"),
    CAR_SIGNAL_CIRCLE(() -> buildFilledCircleTexture(StaticCar.SIGNAL_RANGE)),
    WHITE_PIXEL(() -> buildColoredPixelTexture(Color.WHITE)),
    HUD_LABEL_BACKGROUND(() -> buildColoredPixelTexture(new Color(0f, 0f, 0f, 0.8f)));

    private final String path;
    private final Supplier<Texture> supplier;
    private Texture cachedTexture;
    private TextureRegion cachedRegion;

    Textures(Supplier<Texture> supplier) {
        this.path = null;
        this.supplier = Objects.requireNonNull(supplier);
    }

    Textures(String path) {
        this.path = Objects.requireNonNull(path);
        this.supplier = null;
    }

    public TextureRegion getRegion() {
        if (this.cachedTexture == null) {
            this.cachedTexture = this.path != null
                ? new Texture(this.path)
                : Objects.requireNonNull(this.supplier).get();
            this.cachedRegion = new TextureRegion(this.cachedTexture);
        }
        return this.cachedRegion;
    }

    public TextureRegion getRegion(int x, int y, int width, int height) {
        return new TextureRegion(this.getRegion(), x, y, width, height);
    }

    public static void disposeAll() {
        for (Textures asset : Textures.values()) {
            if (asset.cachedTexture != null) {
                asset.cachedTexture.dispose();
                asset.cachedTexture = null;
                asset.cachedRegion = null;
            }
        }
    }

    private static Texture buildColoredPixelTexture(Color color) {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        try {
            pixmap.setColor(color);
            pixmap.fill();
            return new Texture(pixmap);
        } finally {
            pixmap.dispose();
        }
    }

    private static Texture buildFilledCircleTexture(float radius) {
        Pixmap pixmap = new Pixmap((int) (radius * 2), (int) (radius * 2), Pixmap.Format.RGBA8888);
        try {
            pixmap.setColor(Color.WHITE);
            pixmap.fillCircle((int) radius, (int) radius, (int) radius);
            return new Texture(pixmap);
        } finally {
            pixmap.dispose();
        }
    }

}
