public class BatteryService {
    private int level;

    public BatteryService(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public boolean isLow() {
        return level < 20;
    }

    public boolean isFullyCharged() {
        return level == 100;
    }

    public void charge(int minutes) {
        this.level = Math.min(100, level + minutes * 2);
    }
}
