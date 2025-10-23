public class ElectricCar extends Car1 {
    private int batteryCapacity;
    private double chargingTime;

    
    public ElectricCar(String brand, int year, String model, String fuelType,
                       int batteryCapacity, double chargingTime) {
        super(brand, year, model, fuelType);  
        this.batteryCapacity = batteryCapacity;
        this.chargingTime = chargingTime;
    }

   
    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    
    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

   
    public double getChargingTime() {
        return chargingTime;
    }

    
    public void setChargingTime(double chargingTime) {
        this.chargingTime = chargingTime;
    }

   
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Charging Time: " + chargingTime + " hours");
    }
}

class GacolineCar extends Car1 {
    private int tankCapacity;
    private double fuelEfficiency;

    
    public GacolineCar(String brand, int year, String model, String fuelType,
                       int tankCapacity, double fuelEfficiency) {
        super(brand, year, model, fuelType);  
        this.tankCapacity = tankCapacity;
        this.fuelEfficiency = fuelEfficiency;
    }

   
    public int getTankCapacity() {
        return tankCapacity;
    }

    
    public void setTankCapacity(int tankCapacity) {
        this.tankCapacity = tankCapacity;
    }

    
    public double getFuelEfficiency() {
        return fuelEfficiency;
    }

    
    public void setFuelEfficiency(double fuelEfficiency) {
        this.fuelEfficiency = fuelEfficiency;
    }

    
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Tank Capacity: " + tankCapacity + " L");
        System.out.println("Fuel Efficiency: " + fuelEfficiency + " km/L");
    }
}


