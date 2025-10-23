public class Motorcycle extends Vehicle3 {
    private int engineCapacity;
    private String type;

    
    public Motorcycle(String brand, int year, int engineCapacity, String type) {
        super(brand, year);  
        this.engineCapacity = engineCapacity;
        this.type = type;
    }

    
    public int getEngineCapacity() {
        return engineCapacity;
    }

    
    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    
    public String getType() {
        return type;
    }

    
    public void setType(String type) {
        this.type = type;
    }

    
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Engine Capacity: " + engineCapacity + " cc");
        System.out.println("Type: " + type);
    }
}

