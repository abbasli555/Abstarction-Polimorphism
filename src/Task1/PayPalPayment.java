package Task1;

public class PayPalPayment extends Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " Azn with PayPal");
    }
}
