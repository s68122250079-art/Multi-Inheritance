public class RescueRobot implements Flyable, Drivable, ThermalSensor, Communicable {
    private String id;
    private Battery battery = new Battery(); // [cite: 168]
    private GPSTracker gps = new GPSTracker(); // [cite: 169]
    private ThermalCamera thermal = new ThermalCamera(); // [cite: 170]

    public RescueRobot(String id) { this.id = id; }

    // แก้ไขเมธอดชื่อชนกัน (Default Method Collision) [cite: 160]
    @Override
    public String status() {
        return "ROBOT: " + Flyable.super.status() + " + " + Drivable.super.status(); // [cite: 161]
    }

    // Implementing Flyable
    public void takeOff() { battery.drain(10); System.out.println(id + " taking off..."); }
    public void land() { System.out.println(id + " landing safely."); }
    public double maxAltitude() { return 500.0; }

    // Implementing Drivable
    public void startEngine() { battery.drain(5); System.out.println("Engine started."); }
    public void stopEngine() { System.out.println("Engine stopped."); }
    public double maxSpeed() { return 60.0; }

    // Implementing ThermalSensor
    public double readTemperatureC() { return thermal.getTemp(); }
    public boolean detectHuman(double threshold) { 
        battery.drain(2); 
        return thermal.checkHuman(readTemperatureC(), threshold); 
    }

    // Implementing Communicable
    public String getDeviceId() { return id; }
    public void send(String message) {
        battery.drain(1);
        // แสดงผล format: ID=..., POS=..., MSG=... [cite: 174]
        System.out.println("[SEND] ID=" + id + ", POS=" + gps.getCurrentPosition() + ", MSG=" + message);
    }

    // Helper for GPS
    public void updateLocation(double lat, double lon) { gps.updatePosition(lat, lon); }
}