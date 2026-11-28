package pl.kacpixcrf.autofarm.core;

public final class ReplantTask {
    public int ticksLeft;
    public final Runnable task;

    public ReplantTask(int ticksLeft, Runnable task) {
        this.ticksLeft = ticksLeft;
        this.task = task;
    }
}
