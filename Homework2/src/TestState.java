public class TestState {
    public static void main(String[] args) {
        Order o = new Order(100);
        o.setPaymentStrategy(amount -> { System.out.println("Test payment"); return amount; });

        o.ship();     // ❌ Pending
        o.pay();      // ✅ -> Paid
        o.pay();      // ❌ already paid
        o.ship();     // ✅ -> Shipped
        o.cancel();   // ❌ cannot cancel shipped
        o.deliver();  // ✅ -> Delivered
        o.ship();     // ❌ Delivered
        System.out.println(o);
    }
}