public class PaidState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("❌ Order is already paid (Paid)");
    }
    @Override
    public void ship(Order order) {
        System.out.println("✅ Order shipped");
        order.setState(new ShippedState());
    }
    @Override
    public void deliver(Order order) {
        System.out.println("❌ Cannot deliver an order that has not been shipped (Paid)");
    }
    @Override
    public void cancel(Order order) {
        System.out.println("✅ Order cancelled (refund will be issued)");
        order.setState(new CancelledState());
    }
    @Override
    public String getName() { return "Paid"; }
}