package io.gonzastd.noclick.levels.level1;

import io.gonzastd.noclick.noclick.assets.Textures;

public enum Level1Npcs {
    NPC1(1, 1, 4, Textures.CHARACTER_SPRITESHEET_NPC1),
    NPC2(2, 11, 14, Textures.CHARACTER_SPRITESHEET_NPC2),
    NPC3(3, 5, 10, Textures.CHARACTER_SPRITESHEET_NPC3),
    NPC4(4, 15, 20, Textures.CHARACTER_SPRITESHEET_NPC4);

    private final int number;
    private final int firstParkingSlot;
    private final int lastParkingSlot;
    private final Textures spriteSheet;

    Level1Npcs(int number, int firstParkingSlot, int lastParkingSlot, Textures spriteSheet) {
        this.number = number;
        this.firstParkingSlot = firstParkingSlot;
        this.lastParkingSlot = lastParkingSlot;
        this.spriteSheet = spriteSheet;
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

    public Textures getSpriteSheet() {
        return this.spriteSheet;
    }
}
