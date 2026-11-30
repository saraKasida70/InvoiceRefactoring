
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    // Payment methods using Strategy and Adapter patterns
    private static final Map<String, PaymentStrategy> PAYMENTS =
            new LinkedHashMap<>();

    static {
        PAYMENTS.put("1", new CardPayment());
        PAYMENTS.put("2", new CashOnDelivery());
        PAYMENTS.put("3", new PayPalAdapter(new ExternalPayPalLib()));
    }

    private static final Scanner scanner = new Scanner(System.in);

    private static Order currentOrder = null;

    // Facade: coordinates all checkout services
    private static final CheckoutFacade checkoutFacade =
            new CheckoutFacade(
                    new InventoryService(),
                    new ShippingService(),
                    new NotificationService()
            );

    public static void main(String[] args) {

        System.out.println("=== Simple Order Management System ===");
        System.out.println("Run mode: 1) Interactive menu   2) Demo");
        System.out.print("Choose: ");

        String mode = scanner.nextLine().trim();

        if (mode.equals("2")) {
            runDemo();
        } else {
            runMenu();
        }

        System.out.println("Goodbye!");
    }

    // ================= Interactive Menu =================

    private static void runMenu() {

        boolean running = true;

        while (running) {

            printMenu();

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    createOrder();
                    break;

                case "2":
                    choosePayment();
                    break;

                case "3":
                    withOrder(() -> checkoutFacade.placeOrder(currentOrder));
                    break;

                case "4":
                    withOrder(() -> currentOrder.deliver());
                    break;

                case "5":
                    withOrder(() -> currentOrder.cancel());
                    break;

                case "6":
                    withOrder(() -> System.out.println(currentOrder));
                    break;

                case "7":
                    running = false;
                    break;

                default:
                    System.out.println("❌ Invalid choice, try again");
            }
        }
    }

    private static void printMenu() {

        System.out.println("\n----------- MENU -----------");
        System.out.println("1) Create order");
        System.out.println("2) Choose payment method");
        System.out.println("3) Checkout (Pay + Ship + Notify)");
        System.out.println("4) Deliver");
        System.out.println("5) Cancel");
        System.out.println("6) Show status");
        System.out.println("7) Exit");
        System.out.print("Choose: ");
    }

    // ================= Create Order =================

    private static void createOrder() {

        System.out.print("Enter order total: ");

        try {

            double total = Double.parseDouble(
                    scanner.nextLine().trim()
            );

            if (total <= 0) {
                System.out.println("❌ Total must be greater than 0");
                return;
            }

            currentOrder = new Order(total);

            System.out.println("✅ Created: " + currentOrder);

        } catch (NumberFormatException e) {

            System.out.println("❌ Invalid number");
        }
    }

    // ================= Choose Payment =================

    private static void choosePayment() {

        if (currentOrder == null) {
            System.out.println("❌ Create an order first (option 1)");
            return;
        }

        System.out.println("Payment methods:");

        for (Map.Entry<String, PaymentStrategy> e :
                PAYMENTS.entrySet()) {

            System.out.println(
                    "  " + e.getKey() + ") " +
                            e.getValue().getClass().getSimpleName()
            );
        }

        System.out.print("Choose: ");

        PaymentStrategy strategy =
                PAYMENTS.get(scanner.nextLine().trim());

        if (strategy == null) {
            System.out.println("❌ Invalid payment method");
            return;
        }

        currentOrder.setPaymentStrategy(strategy);
    }

    // ================= Check Order =================

    private static void withOrder(Runnable action) {

        if (currentOrder == null) {
            System.out.println("❌ Create an order first (option 1)");
            return;
        }

        action.run();
    }

    // ================= Demo =================

    private static void runDemo() {

        // Successful checkout with all payment methods

        for (Map.Entry<String, PaymentStrategy> e :
                PAYMENTS.entrySet()) {

            String name = e.getValue().getClass().getSimpleName();

            System.out.println(
                    "\n===== Full Checkout with " + name + " ====="
            );

            Order order = new Order(100);

            order.setPaymentStrategy(e.getValue());

            checkoutFacade.placeOrder(order);

            order.deliver();

            System.out.println(order);
        }

        // Test out of stock scenario

        System.out.println("\n===== Out of Stock Scenario =====");

        InventoryService unavailableInventory =
                new InventoryService(false);

        CheckoutFacade failedCheckout =
                new CheckoutFacade(
                        unavailableInventory,
                        new ShippingService(),
                        new NotificationService()
                );

        Order failedOrder = new Order(150);

        failedOrder.setPaymentStrategy(PAYMENTS.get("1"));

        failedCheckout.placeOrder(failedOrder);

        System.out.println(failedOrder);

        // Switching payment strategies

        System.out.println(
                "\n===== Same Order, Different Payment Methods ====="
        );

        for (Map.Entry<String, PaymentStrategy> e :
                PAYMENTS.entrySet()) {

            System.out.println(
                    "-- Previewing with " +
                            e.getValue().getClass().getSimpleName()
            );

            System.out.println(
                    "Amount charged: " +
                            e.getValue().pay(100)
            );
        }

        // Illegal transitions to demonstrate State pattern

        System.out.println("\n===== Illegal Transitions =====");

        Order order = new Order(50);

        order.setPaymentStrategy(PAYMENTS.get("1"));

        order.ship();      // Invalid: Pending
        order.deliver();   // Invalid: Pending

        order.pay();       // Valid: Pending -> Paid
        order.pay();       // Invalid: Already Paid

        order.ship();      // Valid: Paid -> Shipped
        order.cancel();    // Invalid: Shipped

        order.deliver();   // Valid: Shipped -> Delivered
        order.ship();      // Invalid: Delivered
        order.cancel();    // Invalid: Delivered

        System.out.println(order);

        // Cancel scenario

        System.out.println("\n===== Cancel Scenario =====");

        Order cancelledOrder = new Order(75);

        cancelledOrder.cancel();

        cancelledOrder.pay();

        System.out.println(cancelledOrder);
    }
}
