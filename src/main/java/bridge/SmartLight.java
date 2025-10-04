package bridge;

public class SmartLight extends SmartDevice {

    public SmartLight(DevicePlatform platform) {
        super(platform);
    }

    @Override
    public void operate() {
        platform.connect();
        platform.sendCommand("Turn on the light");
    }
}
