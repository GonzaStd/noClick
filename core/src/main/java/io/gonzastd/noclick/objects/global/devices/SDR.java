package io.gonzastd.noclick.objects.global.devices;


import com.badlogic.gdx.Input;

import java.util.List;

public class SDR extends Device {
    public static final String NAME = "Software Defined Radio";

    public SDR() {
        super(
            SDR.NAME,
            List.of(
                new Action(Input.Keys.C, "Copy Signal", null),
                new Action(Input.Keys.R, "Repeat Signal", null),
                new Action(Input.Keys.J, "Inhibit Signal", null)
            )
        );
    }
}
