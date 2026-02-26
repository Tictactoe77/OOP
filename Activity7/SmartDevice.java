// Base Class
class SmartDevice {

    protected String deviceName;
    protected boolean isOn;

    // Constructor
    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
        this.isOn = false; // Default is off
    }

    // Toggle power
    public void togglePower() {
        isOn = !isOn;
    }

    // Display status
    public void displayStatus() {
        System.out.println("Device: " + deviceName);
        System.out.println("Power Status: " + (isOn ? "ON" : "OFF"));
    }
}

// Subclass SmartLight
class SmartLight extends SmartDevice {

    private int brightness; // 0–100

    public SmartLight(String deviceName) {
        super(deviceName);
        this.brightness = 0;
    }

    // Set brightness only if device is ON
    public void setBrightness(int level) {
        if (isOn) {
            if (level >= 0 && level <= 100) {
                brightness = level;
            } else {
                System.out.println("Brightness must be between 0 and 100.");
            }
        } else {
            System.out.println("Cannot set brightness. The light is OFF.");
        }
    }

    // Override displayStatus
    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("Brightness Level: " + brightness);
    }
}

// Subclass SmartThermostat
class SmartThermostat extends SmartDevice {

    private double temperature;

    public SmartThermostat(String deviceName) {
        super(deviceName);
        this.temperature = 20.0; // Default temperature
    }

    public void setTemperature(double temp) {
        temperature = temp;

        if (temp > 30) {
            System.out.println("Warning: Temperature set above 30°C!");
        }
    }

    // Override displayStatus
    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("Current Temperature: " + temperature + "°C");
    }
}