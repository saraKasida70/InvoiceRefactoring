
import java.util.HashMap;
import java.util.Map;

public class CachingOrderService implements OrderService {

    private OrderService orderService;

    private Map<Integer, Order> cache = new HashMap<>();

    public CachingOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public Order createOrder(double total) {

        return orderService.createOrder(total);
    }

    @Override
    public Order getOrder(int id) {

        if (cache.containsKey(id)) {

            System.out.println("[CACHE] Cache hit for order #" + id);

            return cache.get(id);
        }

        System.out.println("[CACHE] Cache miss for order #" + id);

        Order order = orderService.getOrder(id);

        if (order != null) {
            cache.put(id, order);
        }

        return order;
    }
}
