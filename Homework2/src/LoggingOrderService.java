
public class LoggingOrderService implements OrderService {

    private OrderService orderService;

    public LoggingOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public Order createOrder(double total) {

        System.out.println("[LOG] Creating order...");

        Order order = orderService.createOrder(total);

        System.out.println("[LOG] Order created successfully: " + order.getId());

        return order;
    }

    @Override
    public Order getOrder(int id) {

        System.out.println("[LOG] Searching for order #" + id);

        Order order = orderService.getOrder(id);

        System.out.println("[LOG] Search completed for order #" + id);

        return order;
    }
}
