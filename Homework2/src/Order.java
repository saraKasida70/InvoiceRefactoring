public class Order {
    private static int counter = 1;

    private final int id;
    private final double total;
    private OrderState state;
    private PaymentStrategy paymentStrategy;

    public Order(double total) {
        this.id = counter++;
        this.total = total;
        this.state = new PendingState();
    }

    // ---- Delegate operations to the current state (State pattern) ----
    public void pay()     { state.pay(this); }
    public void ship()    { state.ship(this); }
    public void deliver() { state.deliver(this); }
    public void cancel()  { state.cancel(this); }

    // ---- Payment strategy (Strategy pattern) ----
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
        System.out.println("💳 Payment method selected for order #" + id);
    }

    // Called from PendingState only
    double processPayment() {
        if (paymentStrategy == null) {
            throw new IllegalStateException("No payment method selected");
        }
        return paymentStrategy.pay(total);
    }

    public boolean hasPaymentStrategy() { return paymentStrategy != null; }

    // ---- Getters / Setters ----
    void setState(OrderState state) { this.state = state; }
    public String getStateName()    { return state.getName(); }
    public int getId()              { return id; }
    public double getTotal()        { return total; }

    @Override
    public String toString() {
        return "Order #" + id + " | Total: " + total + " | State: " + state.getName();
    }
}