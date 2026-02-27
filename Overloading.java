class Calculator{
    int add(int a,int b){
        return a+b;
    }
    double add(double a,double b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b;
    }
}public class Overloading {
    public static void main(String[] args) {
        Calculator o=new Calculator();
        System.out.println(o.add(10,20));
        System.out.println(o.add(1.25,2.20));
        System.out.println(o.add(10,20,30));
    }
    
}
