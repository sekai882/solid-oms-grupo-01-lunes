public class EmailNotification implements EmailNotificationService {
    @Override
    public void sendEmail(String message) {
        System.out.println("EMAIL: " + message);
    }
}
