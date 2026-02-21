/**
 * Implements NotificationMedium and allows notifications to be sent via WhatsApp.
 * @author Loralee Pomilla
 * @version 1.0
 */

public class WhatsAppService implements NotificationMedium {
    /**
     * Sends the specified message via WhatsApp.
     * @param message the message to be sent. 
     */
    @Override
    public void send(String message) {
        System.out.println("[WhatsApp] Sending message: " + message);
    }
}