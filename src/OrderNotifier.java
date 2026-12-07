public class OrderNotifier {
    private final EmailNotificationService notifications = new EmailNotification();

    public void notifyOrderConfirmed(Order order) {
        notifications.sendEmail("Order confirmed: " + order.getId());
    }
}