public class ShippedState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("❌ Order is already paid and shipped (Shipped)");
    }
    @Override
    public void ship(Order order) {
        System.out.println("❌ Order is already shipped (Shipped)");
    }
    @Override
    public void deliver(Order order) {
        System.out.println("✅ Order delivered");
        order.setState(new DeliveredState());
    }
    @Override
    public void cancel(Order order) {
        System.out.println("❌ Cannot cancel a shipped order (Shipped)");
    }
    @Override
    public String getName() { return "Shipped"; }
}