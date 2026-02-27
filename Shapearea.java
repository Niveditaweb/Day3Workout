abstract class Shape{
    abstract void CalculateArea();
}
class Circle extends Shape{
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }   
    void CalculateArea(){   
        System.out.println("The area of the circle is "+2*3.142*radius*radius);    
    }
}
class Rectangle extends Shape{
   double length;
   double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    void CalculateArea(){
        System.out.println("The area of the Rectangle is "+length * width);
    }
}
class Triangle extends Shape {

    private double base;
    private double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    void CalculateArea(){
        System.out.println("The area of the Triangle is "+0.5 * base * height);
    }
}
public class Shapearea {
    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(4, 6);
        Shape s3 = new Triangle(3, 8);
        s1.CalculateArea();
        s2.CalculateArea();
        s3.CalculateArea();
    }
}
