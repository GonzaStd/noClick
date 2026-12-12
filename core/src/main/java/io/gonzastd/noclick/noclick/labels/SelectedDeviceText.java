package io.gonzastd.noclick.noclick.labels;

import com.badlogic.gdx.Input;
import io.gonzastd.noclick.objects.global.devices.Action;
import io.gonzastd.noclick.objects.global.devices.Device;

import java.util.List;

public class SelectedDeviceText extends TextLabel {
    int number;
    String deviceName;
    List<Action> actions;

    public SelectedDeviceText(int number, Device device) {
        this.number = number;
        if (device != null) {
            this.deviceName = device.getName();
            this.actions = device.getActions();
        } else {
            if (this.number != 1)
                throw new IllegalStateException("the only null device number should be number 1 (first index)");
        }

    }

    @Override
    public String getText() {
        String text;
        if (this.deviceName != null || this.actions != null) {
            text = " " + this.number + ") Device Selected: " + this.deviceName + "\n";
            for (Action action : this.actions) {
                text = text.concat("  " + Input.Keys.toString(action.getKeycode()) + " -> " + action.getFixedMessage() + "\n");
            }
        } else {
            text = " " + this.number + ") Empty hand";
        }

        return text;
    }
}
