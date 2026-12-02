package io.gonzastd.noclick.objects.global.tiled;

public enum WaypointEntityName {
    NPC("npc"),
    STATIC_CAR("slot");

    final String string;

    WaypointEntityName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Argument \"name\" cannot be null.");
        }
        if (name.chars().anyMatch(Character::isDigit)) {
            throw new IllegalArgumentException("Argument \"name\" shouldn't have any number. The argument you entered" +
                "has one or more: " + name);
        }

        this.string = name;
    }

    public String getString() {
        return this.string;
    }
}
