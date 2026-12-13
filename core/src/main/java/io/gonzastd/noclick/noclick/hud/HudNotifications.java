package io.gonzastd.noclick.noclick.hud;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ScalingViewport;
import io.gonzastd.noclick.noclick.CustomScaling;
import io.gonzastd.noclick.noclick.labels.LabelTypes;
import io.gonzastd.noclick.noclick.labels.NotificationText;
import io.gonzastd.noclick.noclick.labels.OutcomeNotificationText;
import io.gonzastd.noclick.noclick.labels.TextLabel;
import io.gonzastd.noclick.objects.types.Timerizable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

final class HudNotifications {
    private static final int MAX_NOTIFICATIONS = 4;
    private static final float DURATION = 2.5f;
    private static final float MARGIN = 12f;
    private static final float GAP = 4f;
    private static final float PADDING = 6f;

    private final Stage stage;
    private final ScalingViewport viewport;
    private final HudLabels labels;
    private final List<HudNotification> notifications = new ArrayList<>();

    HudNotifications(Stage stage, ScalingViewport viewport, HudLabels labels) {
        this.stage = Objects.requireNonNull(stage);
        this.viewport = Objects.requireNonNull(viewport);
        this.labels = Objects.requireNonNull(labels);
    }

    void showNotification(String text) {
        this.add(new NotificationText(text), LabelTypes.NOTIFICATION);
    }

    void showOutcomeNotification(String text) {
        this.add(new OutcomeNotificationText("RESULT: " + text), LabelTypes.OUTCOME_NOTIFICATION);
    }

    void removeDetachedNotifications() {
        for (HudNotification notification : new ArrayList<>(this.notifications)) {
            if (notification.getStage() == null) {
                this.notifications.remove(notification);
            }
        }
    }

    void updateViewport() {
        for (HudNotification notification : this.notifications) {
            this.position(notification);
        }
    }

    private void add(TextLabel text, LabelTypes type) {
        if (this.notifications.size() >= MAX_NOTIFICATIONS) {
            this.notifications.removeFirst().remove();
        }

        int availableSlot;
        try {
            availableSlot = this.findAvailableSlot();
        } catch (IllegalStateException e) {
            throw new IllegalStateException(
                "There should be slots available " +
                    "because add() method removes the first notification if max notifications were reached"
            );
        }
        HudNotification notification = new HudNotification(
            text,
            this.labels.getStyle(type),
            availableSlot
        );
        this.notifications.add(notification);
        this.stage.addActor(notification);
        this.position(notification);
    }

    private int findAvailableSlot() {
        boolean[] occupied = new boolean[MAX_NOTIFICATIONS];
        for (HudNotification notification : this.notifications) {
            occupied[notification.slot] = true;
        }
        for (int slot = 0; slot < occupied.length; slot++) {
            if (!occupied[slot]) {
                return slot;
            }
        }
        throw new IllegalStateException("No notification slot available.");
    }

    private void position(HudNotification notification) {
        float scale = CustomScaling.getPixelScale();
        notification.setPosition(
            this.viewport.getWorldWidth() - notification.getWidth() - MARGIN * scale,
            this.viewport.getWorldHeight() - notification.getHeight() - MARGIN * scale
                - notification.slot * (notification.getHeight() + GAP * scale)
        );
    }

    private static final class HudNotification extends Table {
        private final int slot;
        private final Timerizable lifetime = new Timerizable();

        private HudNotification(TextLabel text, Label.LabelStyle style, int slot) {
            this.slot = slot;
            this.setBackground(style.background);
            this.pad(PADDING * CustomScaling.getPixelScale());
            Label.LabelStyle textStyle = new Label.LabelStyle(style);
            textStyle.background = null;
            this.add(new Label(text.getText(), textStyle)).left().row();
            this.pack();
            this.lifetime.setTimeLeft(DURATION);
        }

        @Override
        public void act(float delta) {
            super.act(delta);
            this.lifetime.updateTimeLeft(delta);
            if (this.lifetime.isTimeFinished()) {
                this.remove();
            }
        }
    }
}
