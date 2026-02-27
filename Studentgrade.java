class Student{
    private String name;
    private double marks;
    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }
    public String calculateGrade() {
        if (marks >= 90)
            return "A";
        else if (marks >= 75)
            return "B";
        else if (marks >= 50)
            return "C";
        else
            return "Fail";
    }
}
class GraduateStudent extends Student {

    private double bonusMarks;

    GraduateStudent(String name, double marks, double bonusMarks) {
        super(name, marks);
        this.bonusMarks = bonusMarks;
    }

    @Override
    public String calculateGrade() {

        double totalMarks = getMarks() + bonusMarks;

        if (totalMarks >= 90)
            return "A+";
        else if (totalMarks >= 75)
            return "A";
        else if (totalMarks >= 60)
            return "B";
        else
            return "Pass";
    }
}
public class Studentgrade {
    public static void main(String[] args) {

        Student s1 = new Student("xyz", 82);
        GraduateStudent s2 = new GraduateStudent("abc", 82, 10);

        System.out.println("Student: " + s1.getName());
        System.out.println("Grade: " + s1.calculateGrade());

        System.out.println();

        System.out.println("Graduate Student: " + s2.getName());
        System.out.println("Grade: " + s2.calculateGrade());
    }
}
