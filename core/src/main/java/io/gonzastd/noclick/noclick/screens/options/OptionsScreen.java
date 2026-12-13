package io.gonzastd.noclick.noclick.screens.options;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScalingViewport;
import io.gonzastd.noclick.levels.Level;
import io.gonzastd.noclick.noclick.CustomScaling;
import io.gonzastd.noclick.noclick.NoClickGame;
import io.gonzastd.noclick.noclick.assets.Fonts;

public class OptionsScreen implements Screen {
    private static final float VOLUME_STEP = 0.1f;

    private final NoClickGame game;
    private final Stage stage;
    private final TextButton.TextButtonStyle buttonStyle;
    private final Label.LabelStyle labelStyle;
    private final Label musicValueLabel;
    private final Label soundValueLabel;

    public OptionsScreen(NoClickGame game) {
        this.game = game;
        int pixelScale = CustomScaling.getPixelScale();
        this.stage = new Stage(new ScalingViewport(
            Scaling.none,
            Level.ORIGINAL_VIRTUAL_WIDTH * pixelScale,
            Level.ORIGINAL_VIRTUAL_HEIGHT * pixelScale
        ));

        this.buttonStyle = new TextButton.TextButtonStyle();
        this.buttonStyle.font = Fonts.DEFAULT_SMALL.getFont();
        this.buttonStyle.fontColor = Color.WHITE;
        this.buttonStyle.overFontColor = Color.GREEN;
        this.buttonStyle.downFontColor = Color.LIGHT_GRAY;

        this.labelStyle = new Label.LabelStyle(Fonts.DEFAULT_SMALL.getFont(), Color.WHITE);

        Table table = new Table();
        table.setFillParent(true);
        table.center();
        table.add(new Label("Options", new Label.LabelStyle(Fonts.TITLE.getFont(), Color.GREEN)))
            .padBottom(24 * pixelScale)
            .row();

        this.musicValueLabel = new Label(this.formatVolume(AudioSettings.getMusicVolume()), this.labelStyle);
        table.add(this.createVolumeRow("Music", this.musicValueLabel, true, pixelScale))
            .padBottom(8 * pixelScale)
            .row();

        this.soundValueLabel = new Label(this.formatVolume(AudioSettings.getSoundVolume()), this.labelStyle);
        table.add(this.createVolumeRow("Sound effects", this.soundValueLabel, false, pixelScale))
            .padBottom(24 * pixelScale)
            .row();

        TextButton backButton = new TextButton("Back", this.buttonStyle);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                OptionsScreen.this.game.returnToMenu();
            }
        });
        table.add(backButton)
            .width(160 * pixelScale)
            .height(28 * pixelScale);

        this.stage.addActor(table);
    }

    private Table createVolumeRow(
        String name,
        Label valueLabel,
        boolean music,
        int pixelScale
    ) {
        Table row = new Table();
        row.add(new Label(name, this.labelStyle)).width(140 * pixelScale).left();
        row.add(this.createVolumeButton("-", music, false, pixelScale)).padRight(8 * pixelScale);
        row.add(valueLabel).width(48 * pixelScale).center();
        row.add(this.createVolumeButton("+", music, true, pixelScale)).padLeft(8 * pixelScale);
        return row;
    }

    private TextButton createVolumeButton(
        String text,
        boolean music,
        boolean increase,
        int pixelScale
    ) {
        TextButton button = new TextButton(text, this.buttonStyle);
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                float currentVolume = music
                    ? AudioSettings.getMusicVolume()
                    : AudioSettings.getSoundVolume();
                float nextVolume = currentVolume + (increase ? OptionsScreen.VOLUME_STEP : -OptionsScreen.VOLUME_STEP);
                nextVolume = Math.clamp(nextVolume, 0f, 1f);

                if (music) {
                    AudioSettings.setMusicVolume(nextVolume);
                    OptionsScreen.this.musicValueLabel.setText(OptionsScreen.this.formatVolume(nextVolume));
                } else {
                    AudioSettings.setSoundVolume(nextVolume);
                    OptionsScreen.this.soundValueLabel.setText(OptionsScreen.this.formatVolume(nextVolume));
                }
            }
        });
        button.setWidth(32 * pixelScale);
        button.setHeight(24 * pixelScale);
        return button;
    }

    private String formatVolume(float volume) {
        return Math.round(volume * 100f) + "%";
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
