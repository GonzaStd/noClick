package io.gonzastd.noclick.objects.global.tiled;

public class WaypointEntityBuilder {
    private final String id;

    public WaypointEntityBuilder(WaypointEntityName name, Integer number) {
        if (number != null) {
            this.id = name.getString() + number;
        } else {
            this.id = name.getString();
        }
    }

    public String getId() {
        return this.id;
    }

    // The "entityId" is the first part of a Tiled waypoint name. For example "npc1".
    // For example the name of a waypoint from Tiled could be: "npc1_step1".
}
