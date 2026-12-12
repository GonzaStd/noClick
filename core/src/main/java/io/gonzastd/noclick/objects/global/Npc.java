package io.gonzastd.noclick.objects.global;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import io.gonzastd.noclick.objects.types.Actionable;
import io.gonzastd.noclick.objects.types.Dependent;
import io.gonzastd.noclick.objects.types.Positionable;
import io.gonzastd.noclick.objects.types.collidable.movable.MovableEntity;
import io.gonzastd.noclick.noclick.assets.Textures;

import java.util.Optional;

public class Npc extends MovableEntity {
    public static final int SPRITE_WIDTH = 16;
    public static final int SPRITE_HEIGHT = 16;

    public static final int BOX_WIDTH = 12;
    public static final int BOX_HEIGHT = 7;

    public static final int HORIZONTAL_SPRITESHEET_SPACING = 0; // Not currently used.
    public static final int VERTICAL_SPRITESHEET_SPACING = 0;

    public static final int FRAMES_PER_MOVE = 4;
    public static final float MOVE_FRAME_DURATION = 0.15f;

    public static final float ARRIVAL_MINIMAL_DISTANCE = 2.0f;

    private final Array<Vector2> waypointsPath;
    private final Vector2 spawnPosition;
    private int currentWaypointIndex = 0;
    private float waitingTimeForReturn;
    private boolean returningToSpawn;
    private boolean waitingToReturn;
    private boolean finished;

    private final Actionable object;

    public Npc(Vector2 spawnPosition, Array<Vector2> waypointsPath, float waitingTimeForReturn, Actionable object, Object dependency) {
        super(
            spawnPosition.x,
            spawnPosition.y,
            60f,
            Textures.CHARACTER_SPRITESHEET,
            (float) Npc.SPRITE_WIDTH,
            (float) Npc.SPRITE_HEIGHT,
            Npc.BOX_WIDTH,
            Npc.BOX_HEIGHT,
            Npc.HORIZONTAL_SPRITESHEET_SPACING,
            Npc.VERTICAL_SPRITESHEET_SPACING,
            Npc.FRAMES_PER_MOVE,
            Npc.MOVE_FRAME_DURATION
        );
        this.waypointsPath = waypointsPath;
        this.spawnPosition = spawnPosition;
        this.waitingTimeForReturn = waitingTimeForReturn;
        this.object = object;
        if (object instanceof Positionable) {
            ((Positionable) object).setPosition(this.getSyncedReadOnlyCenter());
        }
        if (object instanceof Dependent && dependency != null) {
            ((Dependent) object).setDependency(dependency);
        }
    }

    public void handleMovement(float delta) {
        if (this.finished) return;
        if (this.waypointsPath.size == 0) return;

        if (this.waitingToReturn) {
            this.waitingTimeForReturn -= delta;
            if (this.waitingTimeForReturn > 0) {
                this.stop();
                return;
            }

            this.waitingToReturn = false;
            this.object.action();
            this.currentWaypointIndex = this.waypointsPath.size - 2; // because - 1 would be last index (where it is right now)
        }

        Vector2 target = this.returningToSpawn && this.currentWaypointIndex < 0
            ? this.spawnPosition
            : this.waypointsPath.get(this.currentWaypointIndex);

        if (this.getCurrentPositionCopy().dst(target) <= ARRIVAL_MINIMAL_DISTANCE) {
            this.stop();
            this.setPosition(target.x, target.y);

            if (!this.returningToSpawn) {
                if (this.currentWaypointIndex < this.waypointsPath.size - 1) {
                    this.currentWaypointIndex++;
                } else {
                    this.returningToSpawn = true;
                    this.waitingToReturn = true;

                    if (this.object.isActionTogglable()) {
                        this.object.action();
                    }
                }
            } else if (this.currentWaypointIndex >= 0) {
                this.currentWaypointIndex--;
            } else {
                this.finished = true;
            }
            return;
        }

        Vector2 direction = target.cpy().sub(this.getCurrentPositionCopy());
        this.move(direction.x, direction.y);
    }

    public boolean isFinished() {
        return this.finished;
    }
}
