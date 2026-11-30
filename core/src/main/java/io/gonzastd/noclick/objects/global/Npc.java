package io.gonzastd.noclick.objects.global;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import io.gonzastd.noclick.objects.types.Actionable;
import io.gonzastd.noclick.objects.types.Dependent;
import io.gonzastd.noclick.objects.types.Positionable;
import io.gonzastd.noclick.objects.types.collidable.movable.MovableEntity;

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

    private Array<Vector2> waypointsPath; // queue of waypoints
    private int currentWaypointIndex = 0;
    private float waitingTimeForReturn;
    private boolean returningToSpawn;

    private Actionable object;

    public Npc(EntityPointsHandler pointsHandler, float waitingTimeForReturn, Actionable object, Object dependency) {
        super(
            pointsHandler.getSpawnPosition().x,
            pointsHandler.getSpawnPosition().y,
            60f,
            "sprites/character_base_16x16.png",
            (float) Npc.SPRITE_WIDTH,
            (float) Npc.SPRITE_HEIGHT,
            Npc.BOX_WIDTH,
            Npc.BOX_HEIGHT,
            Npc.HORIZONTAL_SPRITESHEET_SPACING,
            Npc.VERTICAL_SPRITESHEET_SPACING,
            Npc.FRAMES_PER_MOVE,
            Npc.MOVE_FRAME_DURATION
        );

        this.waitingTimeForReturn = waitingTimeForReturn;
        this.object = object;
        if (object instanceof Positionable) {
            ((Positionable) object).setPosition(this.getSyncedReadOnlyCenter());
        }
        if (object instanceof Dependent) {
            ((Dependent) object).setDependency(dependency);
        }
    }

    public void handleMovement(float delta) {
        if (this.waypointsPath.size == 0) return;

        Vector2 pendingWaypointPosition = this.waypointsPath.get(this.currentWaypointIndex);

        float distanceToWaypoint = this.getCurrentPositionCopy().dst(pendingWaypointPosition);

        if (distanceToWaypoint <= ARRIVAL_MINIMAL_DISTANCE){
            this.stop(); // Arrived.

            if (!this.returningToSpawn) {
                if (this.currentWaypointIndex == this.waypointsPath.size) {
                    // This waypoint was the last one
                    this.returningToSpawn = true;
                    this.currentWaypointIndex = this.waypointsPath.size - 1;

                    //if (this.object.isActionTogglable()) {
                    //    this.object.action(); // Activate on arrival
                    //}

                    if(this.waitingTimeForReturn > 0) {
                        this.waitingTimeForReturn -= delta;
                    }

                    //this.object.action(); // Activate after waiting if not togglable, Deactivate after waiting if togglable
                }
                this.currentWaypointIndex++;
            } else {
                // Returning to spawn
                this.currentWaypointIndex--;
                if (this.currentWaypointIndex < 0) {
                    this.dispose();
                    this.waypointsPath.clear();
                    return;
                }
            }
            return;
        }

        Vector2 directionToWaypoint = pendingWaypointPosition.cpy().sub(this.getCurrentPositionCopy());
        // waypointPos - thisPos = distance in X and Y to the waypoint
        this.move(directionToWaypoint.x, directionToWaypoint.y);
    }
}
