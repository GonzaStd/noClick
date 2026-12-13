package io.gonzastd.noclick.objects.global.devices;


import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import io.gonzastd.noclick.objects.global.ReadOnlyVector2;
import io.gonzastd.noclick.objects.global.radio.RadioChannel;
import io.gonzastd.noclick.objects.global.radio.RadioReceiver;
import io.gonzastd.noclick.objects.global.radio.RadioSignal;
import io.gonzastd.noclick.objects.global.devices.behavior.Pulse;
import io.gonzastd.noclick.objects.global.devices.behavior.Toggle;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class SDR extends Device {
    public static final String NAME = "Software Defined Radio";

    public SDR(RadioChannel radioChannel, ReadOnlyVector2 position) {
        this(new RadioState(radioChannel, position));
    }

    private SDR(RadioState radioState) {
        super(SDR.NAME, createActions(radioState));
        radioState.register();
    }

    private static List<Action> createActions(RadioState radioState) {
        return List.of(
                new Action(Input.Keys.C, "Copy Opening Signal",
                    new Pulse() {
                        @Override
                        protected Optional<String> onActivation() {
                            return radioState.copySignal();
                        }
                    }),
                new Action(Input.Keys.R, "Repeat Opening Signal",
                    new Pulse() {
                        @Override
                        protected Optional<String> onActivation() {
                            return radioState.transmit(RadioSignal.OPEN);
                        }
                    }),
                new Action(Input.Keys.J, "Jam Signals",
                    new Toggle() {
                        @Override
                        protected Optional<String> whenActive() {
                            radioState.setJammed(true);
                            return Optional.of("Jamming");
                        }

                        @Override
                        protected Optional<String> onDeactivation() {
                            radioState.setJammed(false);
                            return Optional.of("Jamming deactivated");
                        }
                    })
        );
    }

    private static final class RadioState implements RadioReceiver {
        private final RadioChannel channel;
        private final ReadOnlyVector2 position;
        private String openingKeycode;
        private String copiedKeycode;

        private RadioState(RadioChannel channel, ReadOnlyVector2 position) {
            this.channel = Objects.requireNonNull(channel);
            this.position = Objects.requireNonNull(position);
        }

        private void register() {
            this.channel.register(this);
        }

        @Override
        public void receive(RadioSignal signal) {
            if (!this.channel.isWithinSignalRange(signal, this.position)) {
                return;
            }

            if (RadioSignal.OPEN.equals(signal.command())) {
                this.openingKeycode = signal.requireString(RadioSignal.KEYCODE);
            } else if (RadioSignal.CLOSE.equals(signal.command())) {
                this.openingKeycode = null;
            }
        }

        @Override
        public ReadOnlyVector2 getRadioPosition() {
            return this.position;
        }

        private Optional<String> copySignal() {
            if (this.openingKeycode == null) {
                return Optional.of("No car opening signal in range");
            }
            this.copiedKeycode = this.openingKeycode;
            return Optional.of("Keycode copied");
        }

        private Optional<String> transmit(String command) {
            if (this.copiedKeycode == null) {
                return Optional.of("No keycode copied");
            }
            Vector2 currentPosition = this.position.cpy();
            RadioSignal signal = new RadioSignal(
                command,
                Map.of(
                    RadioSignal.KEYCODE, this.copiedKeycode,
                    RadioSignal.SOURCE_X, currentPosition.x,
                    RadioSignal.SOURCE_Y, currentPosition.y
                )
            );
            if (!this.channel.transmit(signal)) {
                return Optional.of("Signal jammed");
            }
            return Optional.of("Signal transmitted");
        }

        private void setJammed(boolean jammed) {
            this.channel.setJammed(jammed);
        }
    }
}
