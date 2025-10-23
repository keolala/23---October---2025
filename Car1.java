public class Car1 extends Vehicle3 {
    private String model;
    private String fuelType;

  
    public Car1(String brand, int year, String model, String fuelType) {
        super(brand, year); 
        this.model = model;
        this.fuelType = fuelType;
    }

    
    public String getModel() {
        return model;
    }

    
    public void setModel(String model) {
        this.model = model;
    }

    
    public String getFuelType() {
        return fuelType;
    }

    
    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

  
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Model: " + model);
        System.out.println("Fuel Type: " + fuelType);
    }
}


