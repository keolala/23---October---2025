public class Main1 {
    public static void main(String[] args) {

        Vehicle3 toyota = new Vehicle3("Toyota", 2022);
        ElectricCar tesla = new ElectricCar("Tesla", 2023, "Model S", "Electric", 100, 1.5);
        Motorcycle honda = new Motorcycle("Honda", 2024, 60, "Gasoline");

        System.out.println("\n=== Vehicle ===");
        toyota.displayInfo();

        System.out.println("\n=== Electric Car ===");
        tesla.displayInfo();

        System.out.println("\n---- Motorcycle ----");
        honda.displayInfo();
    }
}
