class Vehicle{
    Vehicle(){
        System.out.println("this is a vehicle");
    }
}
class FourWheeler extends Vehicle{
FourWheeler(){
    System.out.println("4wheeler vehicle");
}
}
class Car extends FourWheeler{
    Car(){
        System.out.println("this 4 Wheeler vehicle is a car");
    }
}public class Multilevelinheritance {
    public static void main(String[] args) {
        new Car();
    }
}
