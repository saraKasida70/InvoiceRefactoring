public class CancelledState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("❌ Cannot pay for a cancelled order (Cancelled)");
    }
    @Override
    public void ship(Order order) {
        System.out.println("❌ Cannot ship a cancelled order (Cancelled)");
    }
    @Override
    public void deliver(Order order) {
        System.out.println("❌ Cannot deliver a cancelled order (Cancelled)");
    }
    @Override
    public void cancel(Order order) {
        System.out.println("❌ Order is already cancelled (Cancelled)");
    }
    @Override
    public String getName() { return "Cancelled"; }
}