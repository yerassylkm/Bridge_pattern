package bridge;

public interface DevicePlatform {
    void connect();
    void sendCommand(String command);
}
