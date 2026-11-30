public class CashOnDelivery implements PaymentStrategy {
    private static final double FEE = 5.0;

    @Override
    public double pay(double amount) {
        double total = amount + FEE;
        System.out.println("Cash on delivery: " + amount + " + fee " + FEE + " = " + total);
        return total;
    }
}