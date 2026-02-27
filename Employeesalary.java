abstract class Employee{
    abstract double calculateSalary();
    String name;
    int id;
    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }  
}
class FullTimeEmployee extends Employee {
    private double monthlySalary;
    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }
    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}
class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;
    PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}
public class Employeesalary {
    

    public static void main(String[] args) {

        Employee emp1 = new FullTimeEmployee("xyz", 101, 50000);
        Employee emp2 = new PartTimeEmployee("abc", 102, 40, 500);
        emp1.displayInfo();
        System.out.println("Salary: " + emp1.calculateSalary());
        System.out.println();
        emp2.displayInfo();
        System.out.println("Salary: " + emp2.calculateSalary());
    
}
}
