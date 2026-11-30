public class PendingState implements OrderState {
    @Override
    public void pay(Order order) {
        if (!order.hasPaymentStrategy()) {
            System.out.println("❌ Please choose a payment method first");
            return;
        }
        double amount = order.processPayment();
        System.out.println("✅ Payment successful: " + amount);
        order.setState(new PaidState());
    }
    @Override
    public void ship(Order order) {
        System.out.println("❌ Cannot ship an unpaid order (Pending)");
    }
    @Override
    public void deliver(Order order) {
        System.out.println("❌ Cannot deliver an unpaid order (Pending)");
    }
    @Override
    public void cancel(Order order) {
        System.out.println("✅ Order cancelled");
        order.setState(new CancelledState());
    }
    @Override
    public String getName() { return "Pending"; }
}