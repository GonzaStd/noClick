package io.gonzastd.noclick.objects.global;

import io.gonzastd.noclick.objects.types.Timerizable;

public class Timer extends Timerizable {
    float timeLeft;
    public Timer(float timeLeft) {
        this.timeLeft = timeLeft;
    }

    public boolean hasStarted() {
        return this.isTemporary();
    }

    @Override
    public void setTimeLeft(float timeLeft) {
        throw new IllegalCallerException("Timer cannot be set more than once (it is only set by constructor)");
    }

    public void start() {
        super.setTimeLeft(this.timeLeft);
    }
}
