abstract class Patient {
    protected int patientId;
    protected String name;
    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }
    abstract double calculateBill();
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
    }
}
class InPatient extends Patient {

    private int daysAdmitted;
    private double dailyCharge;
    InPatient(int patientId, String name, int daysAdmitted, double dailyCharge) {
        super(patientId, name);
        this.daysAdmitted = daysAdmitted;
        this.dailyCharge = dailyCharge;
    }
    @Override
    double calculateBill() {
        return daysAdmitted * dailyCharge;
    }
}
class OutPatient extends Patient {
    private double consultationFee;
    OutPatient(int patientId, String name, double consultationFee) {
        super(patientId, name);
        this.consultationFee = consultationFee;
    }
    @Override
    double calculateBill() {
        return consultationFee;
    }
}
public class HospitalPatientManagement {
    public static void main(String[] args) {

        Patient p1 = new InPatient(101, "xyz", 5, 2000);
        Patient p2 = new OutPatient(102, "abc", 800);

        p1.displayDetails();
        System.out.println("Total Bill: ₹" + p1.calculateBill());

        System.out.println();

        p2.displayDetails();
        System.out.println("Total Bill: ₹" + p2.calculateBill());
    }
}
