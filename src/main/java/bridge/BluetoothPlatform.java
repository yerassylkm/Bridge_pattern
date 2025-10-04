package bridge;

public class BluetoothPlatform implements DevicePlatform {
    @Override
    public void connect() {
        System.out.println("Connecting via bluetooth  ");
    }
    @Override
    public void sendCommand(String command){
        System.out.println("Sending command over bluetooth:  "+ command);
    }
}
