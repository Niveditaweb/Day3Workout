class Vehicle{
    Vehicle(){
        System.out.println("this is a vehicle");
    }
}
class Bus extends Vehicle{
Bus(){
    System.out.println("this is a vehicle is Bus");
}
}
class Car extends Vehicle{
    Car(){
        System.out.println("this is a vehicle is car");
    }
}public class Hierarchical {
    public static void main(String[] args) {
        new Car();
        new Bus();
    }
}
