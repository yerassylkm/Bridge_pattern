package bridge;

public abstract class SmartDevice {
    protected DevicePlatform platform;
    protected SmartDevice(DevicePlatform platform) {
        this.platform = platform;
    }
    public abstract void operate();
}
