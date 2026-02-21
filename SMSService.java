/**
 * Implements NotificationMedium and allows notifications to be sent via SMS.
 * @author Loralee Pomilla
 * @version 1.0
 */

public class SMSService implements NotificationMedium {
    /**
     * Sends the specified message via SMS.
     * @param message the message to be sent. 
     */
    @Override
    public void send(String message) {
        System.out.println("Sending SMS message: " + message);
    }
}