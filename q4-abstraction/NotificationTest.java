/*
 * Name: Ahmed Sabit Ali
 * Student ID: 22455096
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS notification
        Notification sms = new SmsNotification(
                "0241234567",
                "Your payment was successful.");

        // SMS longer than 160 characters
        String longMessage = "This is a long SMS notification message. "
                + "It demonstrates how the system charges for every "
                + "160 characters or part thereof. "
                + "The message is deliberately made longer than "
                + "160 characters to test the pricing calculation.";

        Notification longSms = new SmsNotification(
                "0551234567",
                longMessage);

        // Valid email notification
        Notification email = new EmailNotification(
                "customer@gmail.com",
                "Your order has been confirmed.");

        // Invalid email notification
        Notification invalidEmail = new EmailNotification(
                "customer@gmail",
                "Please check your email address.");

        // Valid push notification
        Notification push = new PushNotification(
                "tok_123456789",
                "You have a new message.");

        // Invalid push notification
        Notification invalidPush = new PushNotification(
                "invalid_token",
                "This notification should fail.");

        // Add all notifications
        service.addNotification(sms);
        service.addNotification(longSms);
        service.addNotification(email);
        service.addNotification(invalidEmail);
        service.addNotification(push);
        service.addNotification(invalidPush);

        // Send all notifications
        System.out.println("NOTIFICATION RESULTS");
        System.out.println("====================");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n", totalCost);

        // Schedule supported notifications
        System.out.println("\nSCHEDULING RESULTS");
        System.out.println("==================");

        service.scheduleAll("2026-12-27 09:00");
    }
}
