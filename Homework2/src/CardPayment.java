public class CardPayment implements PaymentStrategy {
    @Override
    public double pay(double amount) {
        System.out.println("Paying " + amount + " by card");
        return amount;
    }
}