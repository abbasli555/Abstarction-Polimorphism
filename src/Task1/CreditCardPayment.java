package Task1;

public class CreditCardPayment extends Payment {

    @Override
    public void pay(double amount){
        System.out.println("Paid " +  amount + " Azn whit credit card");
    }
}
