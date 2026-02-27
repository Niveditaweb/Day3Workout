abstract class Student{
    abstract void study();//abstract method
    void attendClass(){//concrete method
        System.out.println("Attending class");;
    }
}
class Section extends Student{
    @Override
    void study(){
        System.out.println("studying for exam");
    }

}
public class Abstraction{
    public static void main(String[] args) {
        Section ab=new Section();
        ab.attendClass();
        ab.study();
    }
}