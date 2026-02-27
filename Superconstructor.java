class Parent{
    Parent(){
        System.out.println("parent method");
    }
}
class Child extends Parent{
    Child(){
        super();
    }
}public class Superconstructor {
    public static void main(String[] args) {
        new Child();
    }
    
}
