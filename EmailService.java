/**
 * Implements NotificationMedium and allows notifications to be sent via email.
 * @author Loralee Pomilla
 * @version 1.0
 */

public class EmailService implements NotificationMedium {
    /**
     * Sends the specified message via email.
     * @param message the message to be sent. 
     */
    @Override
    public void send(String message) {
        System.out.println("Sending email message: " + message);
    }
}