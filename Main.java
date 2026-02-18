public class Main {
    public static void main(String[] args) {
        // 1. สร้าง Rescue Robot [cite: 177]
        RescueRobot rr = new RescueRobot("RR-01");
        
        // 2. updatePosition [cite: 178]
        rr.updateLocation(13.7563, 100.5018);
        System.out.println("Current Status: " + rr.status());

        // 3. Take off & Land [cite: 179]
        rr.takeOff();
        rr.land();

        // 4. Drive test [cite: 180, 181]
        rr.startEngine();
        System.out.println("Max Speed: " + rr.maxSpeed() + " km/h");
        rr.stopEngine();

        // 5. Thermal scan [cite: 182]
        double temp = rr.readTemperatureC();
        System.out.println("Detected Temp: " + temp + "°C");
        if(rr.detectHuman(36.5)) {
            System.out.println("Warning: Human detected!");
        }

        // 6. Send message [cite: 183]
        rr.send("Found hotspot near the building.");
    }
}
