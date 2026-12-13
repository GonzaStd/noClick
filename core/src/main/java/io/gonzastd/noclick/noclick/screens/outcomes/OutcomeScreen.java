package io.gonzastd.noclick.noclick.screens.outcomes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScalingViewport;
import io.gonzastd.noclick.levels.Level;
import io.gonzastd.noclick.noclick.CustomScaling;
import io.gonzastd.noclick.noclick.NoClickGame;
import io.gonzastd.noclick.noclick.assets.Fonts;

abstract class OutcomeScreen implements Screen {
    private final NoClickGame game;
    private final Stage stage;

    OutcomeScreen(NoClickGame game, String title, Color titleColor, String message) {
        this.game = game;
        int pixelScale = CustomScaling.getPixelScale();
        this.stage = new Stage(new ScalingViewport(
            Scaling.none,
            Level.ORIGINAL_VIRTUAL_WIDTH * pixelScale,
            Level.ORIGINAL_VIRTUAL_HEIGHT * pixelScale
        ));

        Table table = new Table();
        table.setFillParent(true);
        table.center();
        Label.LabelStyle titleStyle = new Label.LabelStyle(Fonts.TITLE.getFont(), titleColor);
        table.add(new Label(title, titleStyle)).padBottom(16 * pixelScale).row();

        if (message != null && !message.isBlank()) {
            Label.LabelStyle messageStyle = new Label.LabelStyle(
                Fonts.DEFAULT_MEDIUM.getFont(),
                Color.WHITE
            );
            Label messageLabel = new Label(message, messageStyle);
            messageLabel.setWrap(true);
            messageLabel.setAlignment(Align.center);
            table.add(messageLabel)
                .width(360 * pixelScale)
                .padBottom(24 * pixelScale)
                .row();
        }

        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.font = Fonts.DEFAULT_SMALL.getFont();
        buttonStyle.fontColor = Color.WHITE;
        buttonStyle.overFontColor = Color.GREEN;
        buttonStyle.downFontColor = Color.LIGHT_GRAY;
        TextButton menuButton = new TextButton("Back to menu", buttonStyle);
        menuButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                OutcomeScreen.this.game.returnToMenu();
            }
        });
        table.add(menuButton)
            .width(160 * pixelScale)
            .height(28 * pixelScale);

        this.stage.addActor(table);
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(this.stage);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.04f, 0.05f, 0.08f, 1f);
        this.stage.act(delta);
        this.stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        this.stage.getViewport().update(width, height, true);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void dispose() {
        this.stage.dispose();
    }
}
