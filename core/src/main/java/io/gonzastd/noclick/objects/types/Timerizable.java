package io.gonzastd.noclick.objects.types;

public class Timerizable {
    private boolean temporary;
    private float timeLeft;

    public boolean isTemporary() {
        return this.temporary;
    }

    public float getTimeLeft() {
        if (this.temporary){
            return this.timeLeft;
        } else {
            throw new IllegalCallerException("Time left can only be accessed when object is temporary. " +
                "Please set your time left before using this method, setting it in constructor or using setTimeLeft().");
        }
    }

    public void setTimeLeft(float timeLeft) {
        this.temporary = true;
        this.timeLeft = timeLeft;
    }

    public void updateTimeLeft(float deltaTime) {
        this.timeLeft -= deltaTime;
    }

    public boolean isTimeFinished(){
        if (this.isTemporary()) {
            return (this.getTimeLeft() <= 0f);
        } else {
            throw new IllegalCallerException(
                "This method should only be called if this is temporary." +
                    "This gets temporary when time left is set."
            );
        }
    }
}
