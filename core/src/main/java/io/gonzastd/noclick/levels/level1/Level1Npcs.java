package io.gonzastd.noclick.levels.level1;

public enum Level1Npcs {
    NPC1(1, 1, 4),
    NPC2(2, 5, 10),
    NPC3(3, 11, 14),
    NPC4(4, 15, 20);

    private final int number;
    private final int firstParkingSlot;
    private final int lastParkingSlot;

    Level1Npcs(int number, int firstParkingSlot, int lastParkingSlot) {
        this.number = number;
        this.firstParkingSlot = firstParkingSlot;
        this.lastParkingSlot = lastParkingSlot;
    }

    public int getNumber() {
        return this.number;
    }

    public int getFirstParkingSlot() {
        return this.firstParkingSlot;
    }

    public int getLastParkingSlot() {
        return this.lastParkingSlot;
    }
}
