
public class NotificationService {

    public void sendNotification(Order order) {

        System.out.println(
                "📩 Notification: Your order #" +
                        order.getId() +
                        " has been successfully placed and shipped."
        );

        System.out.println("✅ Notification sent");
    }
}
