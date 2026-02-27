class Vehicle{
    String name;
    double mileage;
    double price;
    Vehicle(String name){
        this.name=name;
    }
    Vehicle( double mileage,double price){
        this.mileage=mileage;
        this.price=price;
    }
    void startEngine() {
        System.out.println("Vehicle engine is starting...");
    }
}
class Car extends Vehicle{
    Car(String name) {
        super(name);
    }
    Car(double mileage, double price) {
        super(mileage, price);
    }
    @Override
    void startEngine() {
        super.startEngine();
        System.out.println("car (" + name + ") engine starts with self/kick start.");
    }
    void display(String name, double mileage, double price){
        System.out.println("Price: " + price + " | Mileage: " + mileage);
    }
}
class Bike extends Vehicle{
     Bike(String name) {
        super(name);
    }
    Bike(double mileage, double price) {
        super(mileage, price);
    }
    @Override
    void startEngine() {
        System.out.println("Bike (" + name + ") engine starts with self/kick start.");
    }
    void display(String name, double mileage, double price){
        System.out.println("Price: " + price + " | Mileage: " + mileage);
    }
}
public class Vehiclesystem {
    public static void main(String[] args) {
        Car v2 = new Car("Toyota");
        Bike v3 = new Bike("Honda");
        v2.startEngine();
        v2.display("Toyota",18.5, 800000);
        v3.startEngine();
        v3.display("Honda",45.0, 90000); 
    }
}
