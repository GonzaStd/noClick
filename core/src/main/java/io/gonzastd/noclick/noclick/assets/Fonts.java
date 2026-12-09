package io.gonzastd.noclick.noclick.assets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

public enum Fonts { // 32 22 14
    DEFAULT(new BitmapFont()),
    PLATES ("fonts/Platde Demo.ttf", 32, FreeTypeFontGenerator.Hinting.Full);
    private final BitmapFont font;

    Fonts(BitmapFont font) {
        this.font = font;
    }

    Fonts(String ttfPath, int size, FreeTypeFontGenerator.Hinting hinting) {
        FreeTypeFontGenerator fontGenerator = new FreeTypeFontGenerator(Gdx.files.internal(ttfPath));
        FreeTypeFontGenerator.FreeTypeFontParameter fontParam =
            new FreeTypeFontGenerator.FreeTypeFontParameter();
        fontParam.size = size;
        fontParam.hinting = hinting;
        fontParam.minFilter = Texture.TextureFilter.Linear;
        fontParam.magFilter = Texture.TextureFilter.Linear;
        this.font = fontGenerator.generateFont(fontParam);
        fontGenerator.dispose();
    }

    public BitmapFont getFont() {
        return this.font;
    }

    public static void disposeAll() {
        for (Fonts f : Fonts.values()) {
            f.font.dispose();
        }
    }
}
