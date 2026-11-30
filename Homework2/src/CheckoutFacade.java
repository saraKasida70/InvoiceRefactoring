public class CheckoutFacade {

    private final InventoryService inventoryService;
    private final ShippingService shippingService;
    private final NotificationService notificationService;

    public CheckoutFacade(
            InventoryService inventoryService,
            ShippingService shippingService,
            NotificationService notificationService) {

        this.inventoryService = inventoryService;
        this.shippingService = shippingService;
        this.notificationService = notificationService;
    }

    public boolean placeOrder(Order order) {
        System.out.println("\n===== Checkout Started =====");

        if (order == null) {
            System.out.println("❌ Checkout stopped: Order is null");
            return false;
        }

        // 1) Inventory
        try {
            if (!inventoryService.checkStock(order)) {
                System.out.println("❌ Checkout stopped: Product is out of stock");
                return false;
            }
        } catch (RuntimeException e) {
            System.out.println("❌ Checkout stopped during inventory check: " + reason(e));
            return false;
        }

        // 2) Payment: Pending -> Paid
        try {
            order.pay();
            if (!"Paid".equals(order.getStateName())) {
                System.out.println("❌ Checkout stopped: Payment failed; current state is "
                        + order.getStateName());
                return false;
            }
        } catch (RuntimeException e) {
            System.out.println("❌ Checkout stopped during payment: " + reason(e));
            return false;
        }

        // 3) Ship the order in the State model: Paid -> Shipped
        try {
            order.ship();
            if (!"Shipped".equals(order.getStateName())) {
                System.out.println("❌ Checkout stopped: Order state did not change to Shipped");
                return false;
            }
        } catch (RuntimeException e) {
            System.out.println("❌ Checkout stopped while changing order state: " + reason(e));
            return false;
        }

        // 4) Shipping service
        try {
            shippingService.shipOrder(order);
        } catch (RuntimeException e) {
            System.out.println("❌ Checkout stopped during shipping service: " + reason(e));
            return false;
        }

        // 5) Notification
        try {
            notificationService.sendNotification(order);
        } catch (RuntimeException e) {
            System.out.println("❌ Checkout stopped while sending notification: " + reason(e));
            return false;
        }

        System.out.println("✅ Checkout completed successfully");
        System.out.println(order);
        return true;
    }

    private String reason(RuntimeException e) {
        return e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
    }
}
