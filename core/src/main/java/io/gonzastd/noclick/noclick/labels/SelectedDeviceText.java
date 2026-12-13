package io.gonzastd.noclick.noclick.labels;

import com.badlogic.gdx.Input;
import io.gonzastd.noclick.objects.global.devices.Action;
import io.gonzastd.noclick.objects.global.devices.Device;

import java.util.List;

public class SelectedDeviceText extends TextLabel {
    private final List<Device> devicesAvailable;
    int number;
    String deviceName;
    List<Action> actions;

    public SelectedDeviceText(int number, Device device) {
        this.devicesAvailable = null;
        this.number = number;
        if (device != null && this.number > 1) {
            this.deviceName = device.getName();
            this.actions = device.getActions();
        } else {
            throw new IllegalStateException("no device can be the first one or null. That's reserved for the hand.");
        }
    }

    public SelectedDeviceText(List<Device> devicesAvailable) {
        this.number = 1;
        this.devicesAvailable = devicesAvailable;
    }

    @Override
    public String getText() {
        String text;
        if (this.deviceName != null || this.actions != null) {
            text = " " + this.number + ") Device Selected: " + this.deviceName + "\n";
            for (Action action : this.actions) {
                text = text.concat("  " + Input.Keys.toString(action.getKeycode()) + " → " + action.getFixedMessage() + "\n");
            }
        } else {
            text = " " + this.number + ") Empty hand\n";
            if (this.devicesAvailable != null) {
                int deviceNumber = 2;
                for (Device device : this.devicesAvailable) {
                    text = text.concat(" " + deviceNumber + ") " + device.getName() + "\n");
                    deviceNumber++;
                }
            } else {
                text = text.concat(" (No devices available)");
            }
            text = text.concat(
                " ESC) Go back to menu (lose progress)"+
                "\n M) Toggle music"
            );
        }

        return text;
    }
}
