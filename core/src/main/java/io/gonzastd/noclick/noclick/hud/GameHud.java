package io.gonzastd.noclick.noclick.hud;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Window;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScalingViewport;
import io.gonzastd.noclick.levels.Level;
import io.gonzastd.noclick.noclick.CustomScaling;
import io.gonzastd.noclick.noclick.assets.Fonts;
import io.gonzastd.noclick.noclick.assets.Textures;
import io.gonzastd.noclick.noclick.labels.TextLabel;

public class GameHud implements Disposable {
    private final ScalingViewport viewport;
    private final SpriteBatch batch;
    private final Stage stage;
    private final HudLabels labels;
    private final HudNotifications notifications;
    private boolean modalOpen;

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

    public void showModalBriefing(String title, String message, Runnable onConfirm) {
        this.showModal(title, message, "OK", null, onConfirm);
    }

    public void showModalConfirmation(String title, String message, Runnable onConfirm) {
        this.showModal(title, message, "Yes", "No", onConfirm);
    }

    private void showModal(
        String title,
        String message,
        String confirmLabel,
        String cancelLabel,
        Runnable onConfirm
    ) {
        if (this.modalOpen) {
            return;
        }

        int pixelScale = CustomScaling.getPixelScale();
        Window.WindowStyle windowStyle = new Window.WindowStyle(
            Fonts.DEFAULT_MEDIUM.getFont(),
            Color.WHITE,
            new TextureRegionDrawable(Textures.HUD_LABEL_BACKGROUND.getRegion())
        );
        Window window = new Window(title, windowStyle);
        window.setModal(true);
        window.setMovable(false);
        window.pad(32 * pixelScale);

        Label.LabelStyle messageStyle = new Label.LabelStyle(
            Fonts.DEFAULT_SMALL.getFont(),
            Color.WHITE
        );
        Label messageLabel = new Label(message, messageStyle);
        messageLabel.setWrap(true);
        window.add(messageLabel)
            .width(300 * pixelScale)
            .padBottom(12 * pixelScale)
            .row();

        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.font = Fonts.DEFAULT_SMALL.getFont();
        buttonStyle.fontColor = Color.WHITE;
        buttonStyle.overFontColor = Color.GREEN;
        buttonStyle.downFontColor = Color.LIGHT_GRAY;
        TextButton confirmButton = new TextButton(confirmLabel, buttonStyle);
        confirmButton.addListener(this.createModalButtonListener(window, onConfirm));
        window.add(confirmButton).width(100 * pixelScale).height(24 * pixelScale);
        if (cancelLabel != null) {
            TextButton cancelButton = new TextButton(cancelLabel, buttonStyle);
            cancelButton.addListener(this.createModalButtonListener(window, null));
            window.add(cancelButton).width(100 * pixelScale).height(24 * pixelScale).padLeft(8 * pixelScale);
        }

        window.pack();
        window.setPosition(
            (this.viewport.getWorldWidth() - window.getWidth()) / 2f,
            (this.viewport.getWorldHeight() - window.getHeight()) / 2f
        );
        this.stage.addActor(window);
        this.modalOpen = true;
        Gdx.input.setInputProcessor(this.stage);
    }

    private ClickListener createModalButtonListener(Window window, Runnable onConfirm) {
        return new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                window.remove();
                GameHud.this.modalOpen = false;
                Gdx.input.setInputProcessor(null);
                if (onConfirm != null) {
                    onConfirm.run();
                }
            }
        };
    }

    public boolean isModalOpen() {
        return this.modalOpen;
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
