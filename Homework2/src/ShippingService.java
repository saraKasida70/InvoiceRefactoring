
public class ShippingService {

    public void shipOrder(Order order) {

        System.out.println(
                "📦 Shipping order #" + order.getId()
        );

        System.out.println("✅ Shipping process completed");
    }
}
