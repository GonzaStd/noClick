package io.gonzastd.noclick.noclick;

import com.badlogic.gdx.graphics.Texture;
import io.gonzastd.noclick.levels.Level;
import io.gonzastd.noclick.levels.level1.StaticCar;
import io.gonzastd.noclick.objects.types.shape.Shape;

import java.util.function.Supplier;

public enum Textures {
    CAR_SIGNAL_CIRCLE(() -> Shape.buildFilledCircleTexture(StaticCar.SIGNAL_RANGE));

    private final Supplier<Texture> supplier;

    Textures(Supplier<Texture> supplier) {
        this.supplier = supplier;
    }

    public Texture create() {
        return this.supplier.get();
    }

}
