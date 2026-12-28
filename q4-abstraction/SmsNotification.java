// David Ackom Hayford| 22483130 | Question 4

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        if (length == 0) {
            return 0.05;
        }
        // Ceiling division: every 160 chars or part of 160 costs GHS 0.05
        int segments = (int) Math.ceil(length / 160.0);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "[SMS] Scheduled for " + getRecipient() + " at " + dateTime;
    }
}
