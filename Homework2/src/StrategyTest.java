
public class StrategyTest {

    public static void main(String[] args) {

        Order order = new Order(100);

        System.out.println("===== Card Payment =====");
        order.setPaymentStrategy(new CardPayment());
        System.out.println("Final amount: " + order.processPayment());

        System.out.println("\n===== Cash On Delivery =====");
        order.setPaymentStrategy(new CashOnDelivery());
        System.out.println("Final amount: " + order.processPayment());

        System.out.println("\n===== PayPal =====");
        order.setPaymentStrategy(
                new PayPalAdapter(new ExternalPayPalLib())
        );
        System.out.println("Final amount: " + order.processPayment());
    }
}
