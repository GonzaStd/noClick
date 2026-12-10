package io.gonzastd.noclick.noclick;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScalingViewport;
import io.gonzastd.noclick.levels.Level;
import io.gonzastd.noclick.levels.labels.*;
import io.gonzastd.noclick.noclick.assets.Textures;
import io.gonzastd.noclick.scenes.LabelConfig;

import java.util.*;

public class GameHud implements Disposable {
    private final ScalingViewport viewport;
    private final SpriteBatch batch;
    private final Stage stage;
    private final Map<Class<? extends TextLabel>, LabelConfig> labelTypes;

    private final Level currentLevel;

    public GameHud(Level level) {
        this.currentLevel = level;
        Drawable defaultLabelBackground = new TextureRegionDrawable(
            Textures.HUD_LABEL_BACKGROUND.getRegion()
        );

        OrthographicCamera camera = new OrthographicCamera();
        int pixelScale = CustomScaling.getPixelScale();
        this.viewport = new ScalingViewport(
            Scaling.none,
            Level.ORIGINAL_VIRTUAL_WIDTH * pixelScale,
            Level.ORIGINAL_VIRTUAL_HEIGHT * pixelScale,
            camera
        );
        this.batch = new SpriteBatch();
        this.labelTypes = new LinkedHashMap<>();
        this.stage = new Stage(this.viewport, this.batch);


        Table topLeftTable = new Table();
        topLeftTable.setFillParent(true);
        topLeftTable.top().left();

        Table bottomLeftTable = new Table();
        bottomLeftTable.setFillParent(true);
        bottomLeftTable.bottom().left();

        Table labelTypeFatherTable;

        LabelTypes[] labelTypes = LabelTypes.values();
        for (int i=0; i<labelTypes.length; i++) {
            LabelTypes labelType = labelTypes[i];
            Table labelTable = new Table();
            labelTable.top();
            if (i != 0) {
                labelTable.defaults().expandX().padLeft(10 * pixelScale).left();
            } else {
                labelTable.defaults().expandX().padTop(10 * pixelScale)
                    .padLeft(10 * pixelScale).left().row(); // Only first one in list.
            }

            Label.LabelStyle labelStyle = labelType.createStyle();
            labelStyle.background = defaultLabelBackground;

            LabelConfig labelConfig = new LabelConfig(labelTable, labelStyle);

            switch (labelType.getAlignment()) {
                case TOP_LEFT -> labelTypeFatherTable = topLeftTable;
                case BOTTOM_LEFT -> labelTypeFatherTable = bottomLeftTable;
                default -> throw new IllegalStateException("the provided alignment is not configured");
            }
            if (i != labelTypes.length - 1) {
                labelTypeFatherTable.add(labelConfig.getTable()).left().row();
            } else {
                labelTypeFatherTable.add(labelConfig.getTable()).left();
            }
            this.labelTypes.put(labelType.getTextLabelChildClass(), labelConfig);
        }
        this.stage.addActor(topLeftTable);
        this.stage.addActor(bottomLeftTable);
    }

    public <T extends TextLabel> void updateLabelsTable(Class<T> labelClass) {
        LabelConfig labelConfig = this.labelTypes.get(labelClass);
        Table table = labelConfig.getTable();
        if (table.hasChildren()) {
            table.clearChildren();
        }

        List<? extends TextLabel> textLabels = this.currentLevel.getTextLabels(labelClass);
        Label.LabelStyle labelsStyle = labelConfig.getStyle();

        for (TextLabel textLabel: textLabels ) {
            Label label = new Label(textLabel.getText(), labelsStyle);
            table.add(label); // for modifiers use table.defaults() at the constructor of this class.
        }
    }

    public void updateViewport(int screenWidth, int screenHeight, boolean centerCamera) {
        this.viewport.update(screenWidth, screenHeight, centerCamera);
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
