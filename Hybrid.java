class Animal{
    Animal(){
        System.out.println("This is a animal");
    }
}
class Dog extends Animal{
    Dog(){
        System.out.println("Dog is a Animal");
    }
}
class Puppy extends Dog{
    Puppy(){
        System.out.println("Puppy Weeps");
    }
}
class Cat extends Animal{
    Cat(){
        System.out.println("Cat meow");
    }
}
public class Hybrid {
    public static void main(String[] args) {
        new Puppy();
        new Cat();
        
    }
    
}
