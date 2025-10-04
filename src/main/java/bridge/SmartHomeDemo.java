package bridge;

public class SmartHomeDemo {
    public static void main(String[] args) {
        SmartDevice wifiLight = new SmartLight(new WiFiPlatform());
        wifiLight.operate();

        SmartDevice bluetoothThermostat = new SmartThermostat(new BluetoothPlatform());
        bluetoothThermostat.operate();
    }
}
