
public class DecoratorTest {

    public static void main(String[] args) {

        OrderService service =
                new LoggingOrderService(
                        new CachingOrderService(
                                new BasicOrderService()
                        )
                );

        System.out.println("===== Creating Order =====");

        Order order = service.createOrder(100);

        System.out.println("\n===== First Search =====");

        service.getOrder(order.getId());

        System.out.println("\n===== Second Search =====");

        service.getOrder(order.getId());
    }
}
