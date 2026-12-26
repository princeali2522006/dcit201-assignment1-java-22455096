/*
 * Name: Ahmed Sabit Ali
 * Student ID: 22455096
 * Question: 4 - Abstraction
 */
public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        int at = getRecipient().indexOf('@');

        return at > 0
                && getRecipient().indexOf('.', at) > at + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime
                + " to " + getRecipient();
    }
}
