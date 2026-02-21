/**
 * Test class for NotificationMedium, EmailService, SMSServivce, WhatsAppService
 * Only change from version 1.0 is including a test line for the newly created WhatsAppService
 * @author Loralee Pomilla
 * @version 2.0
 */

public class AlertSystemTest {
    public static void main(String[] args) {
        AlertSystem alertSystem = new AlertSystem();

        alertSystem.setMedium(new EmailService());
        alertSystem.notifyUser("You are now receiving email messages");

        alertSystem.setMedium(new SMSService());
        alertSystem.notifyUser("You are now receiving SMS messages");

        alertSystem.setMedium(new WhatsAppService());
        alertSystem.notifyUser("You are now receiving WhatsApp messages");

        System.out.println("\nMessage Log:");
        for (String msg : alertSystem.getMessageLog()) {
            System.out.println(msg);
        }
    }
}