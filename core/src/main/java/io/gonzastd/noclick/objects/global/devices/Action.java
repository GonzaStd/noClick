package io.gonzastd.noclick.objects.global.devices;

public  class Action {
    private final int keycode;
    private final String name;
    private final Runnable behavior;

    public Action(int keycode, String name, Runnable behavior) {
        this.keycode = keycode;
        this.name = name;
        this.behavior = behavior;
    }

    public int getKeycode() {
        return this.keycode;
    }

    public String getName() {
        return this.name;
    }

    public void execute() {
        this.behavior.run();
    }
}
