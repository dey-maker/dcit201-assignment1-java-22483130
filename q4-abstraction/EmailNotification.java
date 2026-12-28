// Name: David Ackom Hayford | 22483130 | Question 4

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
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int atIndex = r.indexOf('@');
        int dotIndex = r.lastIndexOf('.');
        // Must have '@' (not at start) and a '.' after '@' (not at the very end)
        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < r.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "[Email] Scheduled for " + getRecipient() + " at " + dateTime;
    }
}
