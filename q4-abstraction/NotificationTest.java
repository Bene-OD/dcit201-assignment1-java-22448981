// Oduro Benedicta Asumaa | 22448981 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures resume tomorrow."));
        service.add(new EmailNotification("student@ug.edu.gh", "Course details are available."));
        service.add(new PushNotification("tok_abc123456789", "Check the app."));
        service.add(new SmsNotification("123", "Invalid SMS recipient."));
        String longMessage = "This is an SMS message that deliberately contains more than 160 characters. "
                + "It is used to demonstrate the SMS pricing rule, where each 160 characters or part of 160 "
                + "costs GHS 0.05.";
        service.add(new SmsNotification("0557654321", longMessage));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-28 09:00");
    }
}
