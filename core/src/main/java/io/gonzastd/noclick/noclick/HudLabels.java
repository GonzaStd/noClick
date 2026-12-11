package io.gonzastd.noclick.noclick;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.kotcrab.vis.ui.building.utilities.Alignment;
import io.gonzastd.noclick.levels.Level;
import io.gonzastd.noclick.noclick.assets.Textures;
import io.gonzastd.noclick.noclick.labels.LabelConfig;
import io.gonzastd.noclick.noclick.labels.LabelTypes;
import io.gonzastd.noclick.noclick.labels.TextLabel;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

final class HudLabels {
    private final Level level;
    private final Stage stage;
    private final Map<Class<? extends TextLabel>, LabelConfig> configs = new LinkedHashMap<>();
    private final Map<LabelTypes, Label.LabelStyle> styles = new EnumMap<>(LabelTypes.class);

    HudLabels(Level level, Stage stage) {
        this.level = Objects.requireNonNull(level);
        this.stage = Objects.requireNonNull(stage);
        Drawable background = new TextureRegionDrawable(Textures.HUD_LABEL_BACKGROUND.getRegion());
        Map<Alignment, Table> tableGroups = new EnumMap<>(Alignment.class);

        for (LabelTypes type : LabelTypes.values()) {
            Label.LabelStyle style = type.createStyle(background);
            this.styles.put(type, style);
            if (type.isNotification()) {
                continue;
            }

            Alignment alignment = type.getAlignment();
            Table tableGroupRecord = tableGroups.get(alignment);
            Table newTableGroup;
            if (tableGroupRecord == null) {
                newTableGroup = this.createAlignedTable(alignment);
                tableGroups.put(alignment, newTableGroup);
            } else {
                throw new AssertionError(
                    "Creation of tableGroups has to be made here, not before. tableGroupRecord always has to be null."
                );
            }
            Table alignedTable = new Table();
            alignedTable.top();
            newTableGroup.add(alignedTable)
                .left()
                .padTop(type.getMarginTop() * CustomScaling.getPixelScale())
                .padLeft(type.getMarginLeft() * CustomScaling.getPixelScale())
                .padBottom(type.getMarginBottom() * CustomScaling.getPixelScale())
                .padRight(type.getMarginRight() * CustomScaling.getPixelScale())
                .row();
            this.configs.put(type.getType(), new LabelConfig(alignedTable, style));
        }
    }

    <T extends TextLabel> void updateLabelsTable(Class<T> labelClass) {
        LabelConfig config = this.getConfig(labelClass);
        this.updateLabelsTable(labelClass, config.getTable());
    }

    <T extends TextLabel> void updateLabelsTable(Class<T> labelClass, Table targetTable) {
        Objects.requireNonNull(targetTable);
        LabelConfig config = this.getConfig(labelClass);
        List<? extends TextLabel> textLabels = this.level.getTextLabels(labelClass);
        targetTable.clearChildren();
        for (TextLabel textLabel : textLabels) {
            targetTable.add(new Label(textLabel.getText(), config.getStyle())).left().row();
        }
    }

    Label.LabelStyle getStyle(LabelTypes type) {
        Label.LabelStyle style = this.styles.get(type);
        if (style == null) {
            throw new IllegalArgumentException("No HUD style registered for " + type);
        }
        return style;
    }

    private LabelConfig getConfig(Class<? extends TextLabel> labelClass) {
        LabelConfig config = this.configs.get(labelClass);
        if (config == null) {
            throw new IllegalArgumentException(
                "No persistent HUD label type registered for " + labelClass.getName()
            );
        }
        return config;
    }

    private Table createAlignedTable(Alignment alignment) {
        Table table = new Table();
        table.setFillParent(true);
        switch (alignment) {
            case TOP_LEFT -> table.top().left();
            case TOP_RIGHT -> table.top().right();
            case BOTTOM_LEFT -> table.bottom().left();
            case BOTTOM_RIGHT -> table.bottom().right();
            default -> throw new IllegalArgumentException("Unsupported HUD table alignment: " + alignment);
        }
        this.stage.addActor(table);
        return table;
    }
}
