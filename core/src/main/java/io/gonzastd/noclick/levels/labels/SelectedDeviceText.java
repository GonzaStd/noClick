package io.gonzastd.noclick.levels.labels;

import com.badlogic.gdx.Input;
import io.gonzastd.noclick.objects.global.devices.Action;

import java.util.List;

public class SelectedDeviceText extends TextLabel {
    int number;
    String deviceName;
    List<Action> actions;

    public SelectedDeviceText(SelectedDeviceText lastDevice, String deviceName, List<Action> actions) {
        if (lastDevice == null) {
            this.number = 2; // First slot is hand
        } else {
            this.number = lastDevice.number + 1;
        }
        this.deviceName = deviceName;
        this.actions = actions;
    }

    @Override
    public String getText() {
        String text = " " + this.number + ") Device Selected: " + this.deviceName + "\n";
        for (Action action : this.actions) {
            text = text.concat("  " + Input.Keys.toString(action.getKeycode()) + " -> " + action.getName());
        }
        return text;
    }
}
