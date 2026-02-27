abstract class Payment {
    abstract void pay(double amount);
}
class CreditCardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}
class UPIPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}
class NetBankingPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Net Banking.");
    }
}
public class Paymentmethod {
    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment();
        Payment p2 = new UPIPayment();
        Payment p3 = new NetBankingPayment();

        p1.pay(5000);
        p2.pay(2500);
        p3.pay(10000);
    }
}
