package io.gonzastd.noclick.levels.level1;

import io.gonzastd.noclick.objects.global.EntityPointsHandler;

public enum Level1Npcs {
    NPC1(1, 1, 4),
    NPC2(2, 5, 10),
    NPC3(3, 11, 14),
    NPC4(4, 15, 20);

    private final String id;
    private final int number;
    private final int firstParkingSlot;
    private final int lastParkingSlot;

    Level1Npcs(int number, int firstParkingSlot, int lastParkingSlot) {
        this.number = number;
        this.id = EntityPointsHandler.buildId("npc", this.number);
        this.firstParkingSlot = firstParkingSlot;
        this.lastParkingSlot = lastParkingSlot;

        if (!this.id.equals(this.name().toLowerCase()))
            throw new IllegalStateException("EntityPoint ID must match NPC enumerator name in lower case. " +
                "(EntityPoint ID: " + this.id + " enumerator name in lower case: " + this.name().toLowerCase() + ")");
    }

    public String getId() {
        return id;
    }

    public int getFirstParkingSlot() {
        return this.firstParkingSlot;
    }

    public int getLastParkingSlot() {
        return this.lastParkingSlot;
    }
}
