// Battery.java
class Battery {
    private double level = 100.0;
    public void drain(double amount) { 
        level = Math.max(0, level - amount); 
        System.out.println("Battery level: " + level + "%");
    }
    public void charge() { level = 100.0; }
    public double getLevel() { return level; }
}

// GPSTracker.java
class GPSTracker {
    private String position = "0.0, 0.0";
    public void updatePosition(double lat, double lon) {
        this.position = lat + ", " + lon;
    }
    public String getCurrentPosition() { return position; }
}

// ThermalCamera.java
class ThermalCamera {
    public double getTemp() { return 25.0 + (Math.random() * 15); } // สุ่มค่า 25-40
    public boolean checkHuman(double temp, double threshold) { return temp >= threshold; }
}