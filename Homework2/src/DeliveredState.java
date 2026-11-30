public class DeliveredState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("❌ Cannot pay for a delivered order (Delivered)");
    }
    @Override
    public void ship(Order order) {
        System.out.println("❌ Cannot ship a delivered order (Delivered)");
    }
    @Override
    public void deliver(Order order) {
        System.out.println("❌ Order is already delivered (Delivered)");
    }
    @Override
    public void cancel(Order order) {
        System.out.println("❌ Cannot cancel a delivered order (Delivered)");
    }
    @Override
    public String getName() { return "Delivered"; }
}