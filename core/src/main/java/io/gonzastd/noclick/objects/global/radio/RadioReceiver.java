package io.gonzastd.noclick.objects.global.radio;

import io.gonzastd.noclick.objects.global.ReadOnlyVector2;

public interface RadioReceiver {
    void receive(RadioSignal signal);

    ReadOnlyVector2 getRadioPosition();
}
