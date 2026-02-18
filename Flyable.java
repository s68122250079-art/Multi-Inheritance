// Flyable.java
public interface Flyable {
    void takeOff();
    void land();
    double maxAltitude();
    default String status() { return "FLY MODE"; } // [cite: 156]
}

// Drivable.java
public interface Drivable {
    void startEngine();
    void stopEngine();
    double maxSpeed();
    default String status() { return "DRIVE MODE"; } // [cite: 158]
}

// ThermalSensor.java
public interface ThermalSensor {
    double readTemperatureC();
    boolean detectHuman(double thresholdC);
}

// Communicable.java
public interface Communicable {
    void send(String message);
    String getDeviceId();
}