package Task1;

public class Main {
    static void main(String[] args) {
        PayPalPayment payment = new PayPalPayment();
        CreditCardPayment payment1 = new CreditCardPayment();
        payment.pay(25.0);
        payment1.pay(26.0);
    }
}
