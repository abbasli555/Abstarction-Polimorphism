package Task5;

public class BankAccount {
    private int accountNumber;
    double balance;

    public BankAccount(int accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance  = balance;
    }

    public void deposite(double amount){
        if (amount > 0) balance += amount;
    }

    public void withdraw(double amount){
        if (amount > 0 && balance > amount) balance -= amount;
    }

    public void displayInfo(){
        System.out.println("Hesab nomresi " + accountNumber);
        System.out.println("Balans " + balance);
    }
}
