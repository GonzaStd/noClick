package io.gonzastd.noclick.levels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import io.gonzastd.noclick.objects.global.devices.Action;
import io.gonzastd.noclick.objects.global.devices.Device;
import io.gonzastd.noclick.objects.global.devices.DeviceActionResult;
import io.gonzastd.noclick.objects.types.collidable.movable.MovableEntity;
import io.gonzastd.noclick.noclick.assets.Textures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Player extends MovableEntity {
    public static final int SPRITE_WIDTH = 16;
    public static final int SPRITE_HEIGHT = 16;

    public static final int BOX_WIDTH = 12;
    public static final int BOX_HEIGHT = 7;

    public static final int HORIZONTAL_SPRITESHEET_SPACING = 0; // Not currently used.
    public static final int VERTICAL_SPRITESHEET_SPACING = 0;

    public static final int FRAMES_PER_MOVE = 4;
    public static final float MOVE_FRAME_DURATION = 0.15f;

    private static final int DEVICES_CAPACITY = 8;

    private static final int SLOTS_MAX_SIZE = DEVICES_CAPACITY + 1;

    private static final int[] SLOT_KEYS = {
        Input.Keys.NUM_1, Input.Keys.NUM_2, Input.Keys.NUM_3,
        Input.Keys.NUM_4, Input.Keys.NUM_5, Input.Keys.NUM_6,
        Input.Keys.NUM_7, Input.Keys.NUM_8, Input.Keys.NUM_9
    };

    private final ArrayList<Device> devices = new ArrayList<>();
    private List<Device> inventory;
    private int selectedSlotIndex = 0;
    private Device selectedDevice = null;

    public Player(float startX, float startY) {
        super(
            startX,
            startY,
            70f,
            Textures.CHARACTER_SPRITESHEET_PLAYER,
            (float) Player.SPRITE_WIDTH,
            (float) Player.SPRITE_HEIGHT,
            Player.BOX_WIDTH,
            Player.BOX_HEIGHT,
            Player.HORIZONTAL_SPRITESHEET_SPACING,
            Player.VERTICAL_SPRITESHEET_SPACING,
            Player.FRAMES_PER_MOVE,
            Player.MOVE_FRAME_DURATION
        );

        //noinspection ConstantValue
        if (Player.SLOT_KEYS.length != Player.SLOTS_MAX_SIZE) {
            throw new IllegalStateException(
                "La cantidad de SLOT_KEYS debe coincidir con DEVICES_CAPACITY + 1"
            );
        }
    }

    public Optional<DeviceActionResult> handleInput() {
        float dx = 0;
        float dy = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.W)) dy += 1;
        if (Gdx.input.isKeyPressed(Input.Keys.S)) dy -= 1;
        if (Gdx.input.isKeyPressed(Input.Keys.D)) dx += 1;
        if (Gdx.input.isKeyPressed(Input.Keys.A)) dx -= 1;

        this.move(dx, dy);

        for (int i = 0; i < this.devices.size() + 1; i++) {
            if (Gdx.input.isKeyJustPressed(SLOT_KEYS[i])) {
                this.selectedSlotIndex = i;
                this.selectedDevice = this.inventory.get(this.selectedSlotIndex);
                break;
            }
        }

        if (this.selectedDevice != null) {
            List<Action> deviceActions = this.selectedDevice.getActions();
            for (Action action : deviceActions) {
                if (Gdx.input.isKeyJustPressed(action.getKeycode())) {
                    return Optional.of(this.selectedDevice.execute(action));
                }
            }
        }

        return Optional.empty();
    }

    public int getSelectedSlotIndex() {
        return this.selectedSlotIndex;
    }

    public Device getSelectedDevice() {
        return this.selectedDevice;
    }

    public void addDevice(Device device) {
        if (this.devices.size() < Player.DEVICES_CAPACITY) {
            this.devices.add(device);
        } else
            throw new IllegalCallerException("You can only store " + Player.DEVICES_CAPACITY + " devices at once.");
    }

    public void initializeInventory() {
        if (this.inventory == null) {
            Device[] slots = new Device[this.devices.size() + 1];
            for (int i = 0; i < this.devices.size(); i++) {
                slots[i + 1] = this.devices.get(i);
            }
            this.inventory = Arrays.asList(slots);
        } else {
            throw new IllegalCallerException("this method should only be called once");
        }
    }

    private List<Device> getInventory() {
        if (this.inventory != null) {
            return this.inventory;
        } else {
            throw new IllegalCallerException("this method should only be called after initializing inventory");
        }
    }

    public List<Device> getAvailableDevices() {
        List<Device> inventory = this.getInventory();
        return inventory.subList(1, inventory.size());
    }
}
