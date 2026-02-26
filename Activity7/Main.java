public class Main {

    public static void main(String[] args) {

        // SmartLight test
        SmartLight livingRoomLight = new SmartLight("Living Room Light");

        livingRoomLight.setBrightness(80); // Should not change (light is OFF)

        livingRoomLight.togglePower(); // Turn ON
        livingRoomLight.setBrightness(80);
        livingRoomLight.displayStatus();

        System.out.println();

        // SmartThermostat test
        SmartThermostat thermostat = new SmartThermostat("Home Thermostat");

        thermostat.togglePower(); // Turn ON
        thermostat.setTemperature(32); // Should print warning
        thermostat.displayStatus();
    }
}