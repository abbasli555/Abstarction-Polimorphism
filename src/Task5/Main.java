package Task5;

public class Main {
    static void main(String[] args) {
        BankAccount bank = new BankAccount(123,200.0);
        SavingsAccount account = new SavingsAccount(124,200.0,25.6);

        bank.deposite(150);
        bank.withdraw(25);
        bank.displayInfo();

        account.addInterest();
        account.displayInfo();

    }
}
