import java.util.ArrayList;

/**
 * Class that sets the medium for messages to be received (email or SMS), sends messages,
 * and keeps a log of all messages sent.
 * @author Loralee Pomilla
 * @version 1.1
 */

public class AlertSystem {

    private NotificationMedium medium;
    // https://www.w3schools.com/java/java_arraylist.asp
    private ArrayList<String> messageLog;

    /**
     * Constructor to create the message log.
     */
    public AlertSystem() {
        this.messageLog = new ArrayList<>();
    }

    /**
     * Sets the medium as either email or SMS messages.
     * @param medium the chosen delivery method.
     */
    public void setMedium(NotificationMedium medium) {
        this.medium = medium;
    }

    /**
     * Notifies the user with a message and adds it to the log.
     * @param message the message to be sent.
     * @throws IllegalStateException if there is no set medium.
     */
    public void notifyUser(String message) {
        if (medium == null) {
            throw new IllegalStateException("Notification medium not set");
        }
        medium.send(message);
        messageLog.add(message);
    }

    /**
     * Returns all messages sent.
     * @return an ArrayList of all sent messages.
     */
    public ArrayList<String> getMessageLog() {
        return messageLog;
    }
}