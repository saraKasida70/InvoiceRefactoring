
import java.util.HashMap;
import java.util.Map;

public class BasicOrderService implements OrderService {

    private Map<Integer, Order> orders = new HashMap<>();

    @Override
    public Order createOrder(double total) {

        Order order = new Order(total);

        orders.put(order.getId(), order);

        System.out.println("Order created and stored: " + order);

        return order;
    }

    @Override
    public Order getOrder(int id) {

        return orders.get(id);
    }
}
