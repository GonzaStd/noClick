package io.gonzastd.noclick.noclick;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScalingViewport;
import io.gonzastd.noclick.levels.Level;
import io.gonzastd.noclick.noclick.labels.TextLabel;

public class GameHud implements Disposable {
    private final ScalingViewport viewport;
    private final SpriteBatch batch;
    private final Stage stage;
    private final HudLabels labels;
    private final HudNotifications notifications;

    public GameHud(Level level) {
        OrthographicCamera camera = new OrthographicCamera();
        int pixelScale = CustomScaling.getPixelScale();
        this.viewport = new ScalingViewport(
            Scaling.none,
            Level.ORIGINAL_VIRTUAL_WIDTH * pixelScale,
            Level.ORIGINAL_VIRTUAL_HEIGHT * pixelScale,
            camera
        );
        this.batch = new SpriteBatch();
        this.stage = new Stage(this.viewport, this.batch);
        this.labels = new HudLabels(level, this.stage);
        this.notifications = new HudNotifications(this.stage, this.viewport, this.labels);
    }

    public <T extends TextLabel> void updateLabelsTable(Class<T> labelClass) {
        this.labels.updateLabelsTable(labelClass);
    }

    public <T extends TextLabel> void updateLabelsTable(Class<T> labelClass, Table targetTable) {
        this.labels.updateLabelsTable(labelClass, targetTable);
    }

    public void updateViewport(int screenWidth, int screenHeight, boolean centerCamera) {
        this.viewport.update(screenWidth, screenHeight, centerCamera);
        this.notifications.updateViewport();
    }

    public void showNotification(String text) {
        this.notifications.showNotification(text);
    }

    public void showOutcomeNotification(String text) {
        this.notifications.showOutcomeNotification(text);
    }

    public void act(float delta) {
        this.stage.act(delta);
        this.notifications.removeDetachedNotifications();
    }

    public void draw() {
        this.stage.draw();
    }

    @Override
    public void dispose() {
        this.stage.dispose();
        this.batch.dispose();
    }
}
