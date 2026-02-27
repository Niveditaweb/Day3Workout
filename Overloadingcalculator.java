class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    double add(double a, double b) {
        return a + b;
    }
    int add(int a, int b, int c) {
        return a + b + c;
    }
}
public class Overloadingcalculator {
    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Sum (int, int): " + calc.add(10, 20));
        System.out.println("Sum (double, double): " + calc.add(5.5, 2.3));
        System.out.println("Sum (int, int, int): " + calc.add(1, 2, 3));
    }
}
