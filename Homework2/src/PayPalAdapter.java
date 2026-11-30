
public class PayPalAdapter implements PaymentStrategy {

    private final ExternalPayPalLib paypal;

    public PayPalAdapter(ExternalPayPalLib paypal) {
        this.paypal = paypal;
    }

    @Override
    public double pay(double amount) {

        System.out.println("Paying by PayPal");

        return paypal.makeTransaction(amount, "USD");
    }
}
