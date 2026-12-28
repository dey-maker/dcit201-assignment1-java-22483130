// Name: David Ackom Hayford |22483130 | Question 4

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Abstract methods: subclasses MUST implement these
    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    // Template method: shared sending logic for all notifications
    public final String send() {
        if (!isValidRecipient()) {
            return "[" + getChannel() + "] FAILED: Invalid recipient (" + recipient + ")";
        }

        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;

        return String.format("[%s] To: %s | Message: \"%s\" | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
