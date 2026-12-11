package io.gonzastd.noclick.noclick.labels;

import io.gonzastd.noclick.objects.global.Timer;

public class TimerText extends TextLabel{
    Timer timer;
    public TimerText(Timer timer) {
        this.timer = timer;
    }

    @Override
    public String getText() {
        int secondsLeft = Math.max(0, (int) this.timer.getTimeLeft());
        int parsedMinutesLeft = secondsLeft / 60;
        int parsedSecondsLeft = secondsLeft % 60;

        return String.format("%d:%02d", parsedMinutesLeft, parsedSecondsLeft);
    }
}
