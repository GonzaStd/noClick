package io.gonzastd.noclick.objects.global.devices;


import com.badlogic.gdx.Input;
import io.gonzastd.noclick.objects.global.devices.behavior.Pulse;
import io.gonzastd.noclick.objects.global.devices.behavior.Toggle;

import java.util.List;
import java.util.Optional;

public class SDR extends Device {
    public static final String NAME = "Software Defined Radio";

    public SDR() {
        super(
            SDR.NAME,
            List.of(
                new Action(Input.Keys.C, "Copy Signal",
                    new Pulse() {
                        @Override
                        protected Optional<String> onActivation() {
                            return Optional.of("Signal copied");
                        }
                    }),
                new Action(Input.Keys.R, "Repeat Signal",
                    new Pulse() {
                        @Override
                        protected Optional<String> onActivation() {
                            return Optional.of("Signal repeated");
                        }
                    }),
                new Action(Input.Keys.J, "Jam Signal",
                    new Toggle() {
                        @Override
                        protected Optional<String> onActivation() {
                            return Optional.of("Jamming");
                        }

                        @Override
                        protected Optional<String> onDeactivation() {
                            return Optional.of("Jamming deactivated");
                        }
                    })
            )
        );
    }
}
