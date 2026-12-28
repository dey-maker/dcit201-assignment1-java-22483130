// David Ackom Hayford|22483130 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // 1. Short valid SMS (1 segment = GHS 0.05)
        service.add(new SmsNotification("0241234567", "Reminder: DCIT 201 lab starts at 9 AM."));

        // 2. Long valid SMS (> 160 chars -> 2 segments = GHS 0.10)
        String longMsg = "Dear Student, please remember to submit your Object-Oriented Programming assignment ZIP file to Sakai before the deadline. Late submissions will not be accepted under any circumstances.";
        service.add(new SmsNotification("0559876543", longMsg));

        // 3. Valid Email (Free)
        service.add(new EmailNotification("kwame.mensah@st.ug.edu.gh", "Your interim assessment grades have been published."));

        // 4. Valid Push Notification (Free, NOT Schedulable)
        service.add(new PushNotification("tok_98a7bc654321", "New announcement posted on Sakai."));

        // 5. Invalid Recipient (Should fail in sendAll and be skipped in scheduleAll)
        service.add(new SmsNotification("12345", "This SMS has an invalid phone number."));

        System.out.println("=== SENDING ALL NOTIFICATIONS ===");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n=== SCHEDULING VALID SCHEDULABLE NOTIFICATIONS ===");
        service.scheduleAll("2026-12-30 08:00");
    }
}
