package bridge;

public class SmartThermostat extends SmartDevice {

    public SmartThermostat(DevicePlatform platform) {
        super(platform);
    }

    @Override
    public void operate() {
        platform.connect();
        platform.sendCommand("Set temperature to 22°C");
    }
}