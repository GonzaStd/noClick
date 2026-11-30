package io.gonzastd.noclick.objects.types.collidable;

import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

public class GameMap extends Collidable {
    private final OrthogonalTiledMapRenderer mapRenderer;

    public GameMap(OrthogonalTiledMapRenderer mapRenderer, float startX, float startY, float spriteWidth, float spriteHeight, float boxWidth, float boxHeight) {
        super(startX, startY, spriteWidth, spriteHeight, boxWidth, boxHeight);
        this.mapRenderer = mapRenderer;
    }

    @Override
    public void draw(com.badlogic.gdx.graphics.g2d.SpriteBatch batch) {
        this.mapRenderer.render();
    }

    @Override
    public void dispose() {
        this.mapRenderer.dispose();
    }
}
