package global;

public abstract class Workable {

    private boolean isActive;
    public abstract void doWork();

    public Workable(boolean active) {
        setActive(active);
    }
    public boolean getActive() {
        return isActive;
    }
    public Workable setActive(boolean active) {
        isActive = active;
        return this;
    }
}
