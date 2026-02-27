class BankAccount{
    private String accountNumber;
    private double balance;
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
    }
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
    public double getBalance() {
        return balance;
    }
   public void setBalance(double balance) {
        this.balance = balance;
    }
}
class SavingsAccount extends BankAccount{
    private double minibal=500;
    SavingsAccount(String accountNumber, double balance){
        
        super(accountNumber,balance);
    }
    @Override
    public void withdraw(double amount) {

        if (getBalance()- amount >= minibal) {
            setBalance(getBalance() - amount);
            System.out.println("Savings Withdrawal: " + amount);
        } else {
            System.out.println("Cannot withdraw! Minimum balance required: 500");
        }

}
}
class CurrentAccount extends BankAccount {
    private double overdraftLimit = 1000;
    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }
    @Override
    public void withdraw(double amount) {

         if (getBalance() + overdraftLimit >= amount) {
            setBalance(getBalance() - amount);
            System.out.println("Current Account Withdrawal: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}
public class Bantaccount {
    public static void main(String[] args) {

        BankAccount savings = new SavingsAccount("SA123", 5000);
        BankAccount current = new CurrentAccount("CA456", 2000);

        savings.withdraw(4600);  
        System.out.println("Savings Balance: " + savings.getBalance());

        System.out.println();

        current.withdraw(2500); 
        System.out.println("Current Balance: " + current.getBalance());
    }
}
