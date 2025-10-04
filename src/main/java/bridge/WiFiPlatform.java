package bridge;

public class WiFiPlatform implements DevicePlatform {
    @Override
    public void connect() {
        System.out.println("Connecting via wi-fi  ");
    }

    @Override
    public void sendCommand(String command) {
        System.out.println("Sending command over wi-fi: "+ command);
    }
}
