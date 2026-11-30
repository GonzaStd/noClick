package io.gonzastd.noclick.objects.global;

import com.badlogic.gdx.math.Vector2;

import java.util.Map;

public class EntityPointsHandler {
    private static final String ID_FORMAT_CONTRACT = "%s%d";
    String id;
    Map<String, Vector2> waypoints;

    public EntityPointsHandler(String name, int number, Map<String, Vector2> waypoints) {
        this.id = EntityPointsHandler.buildId(name, number);
        this.waypoints = waypoints;
    }

    public static String buildId(String name, int number) {
        return EntityPointsHandler.ID_FORMAT_CONTRACT.formatted(name, number);
    }

    public String getId() {
        return this.id;
    }

    public Vector2 getStepPosition(int number) {
        String waypointId = this.id + "_step" + number;
        return this.waypoints.get(waypointId);
    }

    public Vector2 getSpawnPosition() {
        String waypointId =  this.id + "_spawn";
        return this.waypoints.get(waypointId);
    }


}
