package Task5;

public class SavingsAccount extends BankAccount{
    private double interestRate;
    private double interest;


    public SavingsAccount(int accountNumber, double balance,double interestRate ){
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    public void addInterest(){
         balance += balance * interestRate / 100;

    }

    @Override
    public void displayInfo(){
        System.out.println("Balans " + balance);
        System.out.println("Faiz derecesi " + interestRate);
    }


}
