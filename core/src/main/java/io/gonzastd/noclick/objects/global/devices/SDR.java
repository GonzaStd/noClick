package io.gonzastd.noclick.objects.global.devices;


import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import io.gonzastd.noclick.objects.global.ReadOnlyVector2;
import io.gonzastd.noclick.objects.global.radio.RadioChannel;
import io.gonzastd.noclick.objects.global.radio.RadioReceiver;
import io.gonzastd.noclick.objects.global.radio.RadioSignal;
import io.gonzastd.noclick.objects.global.radio.RadioTransmitter;
import io.gonzastd.noclick.objects.global.devices.behavior.Pulse;
import io.gonzastd.noclick.objects.global.devices.behavior.Toggle;

import java.util.List;
import java.util.LinkedHashMap;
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
                new Action(Input.Keys.C, "Copy Signal",
                    new Pulse() {
                        @Override
                        protected Optional<String> onActivation() {
                            return radioState.copySignal();
                        }
                    }),
                new Action(Input.Keys.O, "Open Car",
                    new Pulse() {
                        @Override
                        protected Optional<String> onActivation() {
                            return radioState.transmit(RadioSignal.OPEN);
                        }
                    }),
                new Action(Input.Keys.L, "Lock Car",
                    new Pulse() {
                        @Override
                        protected Optional<String> onActivation() {
                            return radioState.transmit(RadioSignal.CLOSE);
                        }
                    }),
                new Action(Input.Keys.J, "Jam Signal",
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
        private String copiedKeycode;
        //private String copiedCommand;
        //private final Map<String, RadioSignal> detectedSignals = new LinkedHashMap<>();

        private RadioState(RadioChannel channel, ReadOnlyVector2 position) {
            this.channel = Objects.requireNonNull(channel);
            this.position = Objects.requireNonNull(position);
        }

        private void register() {
            this.channel.register(this);
        }

        @Override
        public void receive(RadioSignal signal) {
            if (!RadioSignal.OPEN.equals(signal.command()) && !RadioSignal.CLOSE.equals(signal.command())) {
                return;
            }
            Object keycode = signal.data().get(RadioSignal.KEYCODE);
            /*if (keycode instanceof String receivedKeycode) {
                this.detectedSignals.put(receivedKeycode, signal);
            }*/
        }

        @Override
        public ReadOnlyVector2 getRadioPosition() {
            return this.position;
        }

        private Optional<String> copySignal() {
            List<RadioTransmitter> transmitters = this.channel.getTransmittersInRange(this.position);
            if (transmitters.isEmpty()) {
                return Optional.of("No car key in range");
            }
            if (transmitters.size() > 1) {
                return Optional.of("Multiple car keys in range; unable to copy");
            }

            RadioTransmitter transmitter = transmitters.getFirst();
            this.copiedKeycode = transmitter.getKey();
            //RadioSignal signal = this.detectedSignals.get(this.copiedKeycode);
            //this.copiedCommand = signal == null ? null : signal.command();
            return Optional.of("Keycode copied");
        }

        /*private Optional<String> repeatSignal() {
            if (this.copiedCommand == null) {
                return Optional.of("No signal copied");
            }

            return this.transmit(this.copiedCommand);
        }*/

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
