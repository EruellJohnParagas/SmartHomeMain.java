package oop;

public class Device {

    String deviceName;
    boolean status;
    String location;

    // Static variable to count total devices
    static int deviceCount = 0;

    // Default constructor
    Device() {
        this.deviceName = "Unknown";
        this.status = false;
        this.location = "Unknown";
        deviceCount++; // increment each time a new Device is created
    }

    // Parameterized constructor
    Device(String deviceName, boolean status, String location) {
        this.deviceName = deviceName;
        this.status = status;
        this.location = location;
        deviceCount++; // increment each time a new Device is created
    }

    void turnOn() {
        this.status = true;
        System.out.println(deviceName + " is now ON.");
    }

    void turnOff() {
        this.status = false;
        System.out.println(deviceName + " is now OFF.");
    }

    // Static method to show total number of devices
    static void showDeviceCount() {
        System.out.println("Total devices created: " + deviceCount);
    }
}
___________________
package oop;

public class LightBulb extends Device {
    int brightnessLevel;
    String color;

    // ✅ Constructor A: Full parameters
    public LightBulb(String deviceName, boolean status, String location, int brightnessLevel, String color) {
        super(deviceName, status, location); // calls the constructor from Device
        this.brightnessLevel = brightnessLevel;
        this.color = color;
    }

    // ✅ Constructor B: Only deviceName and location
    public LightBulb(String deviceName, String location) {
        super(deviceName, false, location); // status default is OFF
        this.brightnessLevel = 50;          // default brightness
        this.color = "Warm White";          // default color
    }

    // ✅ Override the displayInfo() method
    @Override
    void displayInfo() {
        super.displayInfo(); // calls displayInfo() of Device
        System.out.println("Brightness: " + brightnessLevel);
        System.out.println("Color: " + color);
    }

    // ✅ Method to adjust brightness
    int adjustBrightness(int level) {
        this.brightnessLevel = level;
        System.out.println("Brightness adjusted to: " + brightnessLevel);
        return brightnessLevel;
    }
}
______________

package oop;

public class Thermostat extends Device {
    double temperature; // in Celsius
    String mode;        // heating or cooling

    // ✅ Override displayInfo() from Device
    @Override
    void displayInfo() {
        super.displayInfo(); // show Device info
        System.out.println("Temperature: " + temperature + "°C");
        System.out.println("Mode: " + mode);
    }

    // ✅ Overloaded setTemperature #1
    double setTemperature(double temp) {
        this.temperature = temp;
        System.out.println("Temperature set to " + temperature + "°C");
        return temperature;
    }

    // ✅ Overloaded setTemperature #2
    double setTemperature(double temp, String mode) {
        this.temperature = temp;
        this.mode = mode;
        System.out.println("Temperature set to " + temperature + "°C in " + mode + " mode.");
        return temperature;
    }
}


______________

package oop;

public class Main {
    public static void main(String[] args) {

        // Create instances to test constructors and methods

        // 1. LightBulb with full parameters
        LightBulb bulb1 = new LightBulb("Bedroom Bulb", true, "Bedroom", 80, "Cool White");

        // 2. LightBulb with only deviceName and location (uses defaults)
        LightBulb bulb2 = new LightBulb("Kitchen Bulb", "Kitchen");

        // 3. Thermostat object
        Thermostat thermostat1 = new Thermostat();

        // Turn devices ON and OFF
        bulb1.turnOn();
        bulb2.turnOff();
        thermostat1.turnOn();

        // Adjust properties
        bulb1.adjustBrightness(90);
        thermostat1.setTemperature(24.5, "Heating");

        // Display information (will use overridden displayInfo() methods)
        bulb1.displayInfo();
        bulb2.displayInfo();
        thermostat1.displayInfo();

        // Show total devices created
        Device.showDeviceCount();
    }
}




