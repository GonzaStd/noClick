package io.gonzastd.noclick.noclick.assets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import io.gonzastd.noclick.noclick.CustomScaling;

public enum Fonts { // 32 22 14
    BITMAP_DEFAULT(new BitmapFont()),
    DEFAULT_MICRO("fonts/OpenSans-Regular.ttf", 8, FreeTypeFontGenerator.Hinting.Full),
    DEFAULT_VERY_SMALL("fonts/OpenSans-Regular.ttf", 12, FreeTypeFontGenerator.Hinting.Full),
    DEFAULT_SMALL("fonts/OpenSans-Regular.ttf", 16, FreeTypeFontGenerator.Hinting.Full),
    DEFAULT_MEDIUM("fonts/OpenSans-Regular.ttf", 22, FreeTypeFontGenerator.Hinting.Full),
    DEFAULT_LARGE("fonts/OpenSans-Regular.ttf", 32, FreeTypeFontGenerator.Hinting.Full),

    CONDENSED_SMALL("fonts/OpenSansCondensed-Light.ttf", 14, FreeTypeFontGenerator.Hinting.Full),
    CONDENSED_MEDIUM("fonts/OpenSansCondensed-Light.ttf", 22, FreeTypeFontGenerator.Hinting.Full),
    CONDENSED_LARGE("fonts/OpenSansCondensed-Light.ttf", 32, FreeTypeFontGenerator.Hinting.Full),

    TITLE("fonts/OpenSauceSans-Black.ttf", 48, FreeTypeFontGenerator.Hinting.Full),
    PLATES ("fonts/Platde Demo.ttf", 32, FreeTypeFontGenerator.Hinting.Full),
    DIGIT_NUMBERS ("fonts/DSEG7Classic-Regular.ttf", 16, FreeTypeFontGenerator.Hinting.Full);

    private final BitmapFont font;

    Fonts(BitmapFont font) {
        this.font = font;
    }

    Fonts(String ttfPath, int size, FreeTypeFontGenerator.Hinting hinting) {
        FreeTypeFontGenerator fontGenerator = new FreeTypeFontGenerator(Gdx.files.internal(ttfPath));
        FreeTypeFontGenerator.FreeTypeFontParameter fontParam =
            new FreeTypeFontGenerator.FreeTypeFontParameter();
        int pixelScale = CustomScaling.getPixelScale();
        fontParam.size = size * pixelScale;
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
