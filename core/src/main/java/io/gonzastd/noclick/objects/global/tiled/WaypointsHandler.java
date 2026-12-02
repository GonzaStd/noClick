package io.gonzastd.noclick.objects.global.tiled;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import java.util.Map;

public class WaypointsHandler {
    private WaypointsHandler() {
    }

    public static Vector2 getStep(
        WaypointEntityBuilder waypointEntity,
        Map<String, Vector2> waypoints,
        int stepNumber
    ) {
        String waypointId = waypointEntity.getId() + "_step" + stepNumber;
        return waypoints.get(waypointId);
    }

    public static Array<Vector2> getAllSteps(
        WaypointEntityBuilder waypointEntity,
        Map<String, Vector2> waypoints
    ) {
        Array<Vector2> allSteps = new Array<>();
        int stepNumber = 1; // There should always be a first step.
        Vector2 step = WaypointsHandler.getStep(waypointEntity, waypoints, stepNumber);
        while (step != null) {
            allSteps.add(step);
            stepNumber++;
            step = WaypointsHandler.getStep(waypointEntity, waypoints, stepNumber);
            // Updates "step" with the next step.
            // If it does not exist, it won't get into while loop, and it won't be added to "allSteps" array.
        }
        if (allSteps.isEmpty()) {
            throw new IllegalStateException(
                "There are no steps in the right form of: '" +
                waypointEntity.getId() + "_step" + "<stepNumber>' " +
                "inside waypoints map (the second argument provided to this method).");
        }
        return allSteps;
    }

    public static Vector2 getSpawnPosition(
        WaypointEntityBuilder waypointEntity,
        Map<String, Vector2> waypoints
    ) {
        String waypointId = waypointEntity.getId() + "_spawn";
        return waypoints.get(waypointId);
    }

    public static Array<Vector2> concatenateEntitiesSteps(
        Map<String, Vector2> waypoints,
        WaypointEntityBuilder... entities
    ) {
        Array<Vector2> fullPath = new Array<>();
        for (WaypointEntityBuilder entity : entities) {
            fullPath.addAll(WaypointsHandler.getAllSteps(entity, waypoints));

        }
        return fullPath;
        // Returns one path of concatenated steps, from all provided entities.
    }

}
