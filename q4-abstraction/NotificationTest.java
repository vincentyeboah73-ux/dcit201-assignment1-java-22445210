// Name: Yeboah Vincent | ID: 22445210 | Question: 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(175); // > 160 chars -> 2 SMS blocks -> GHS 0.10

        service.add(new SmsNotification("0244123456", "Lecture starts at 8:30 AM sharp."));
        service.add(new SmsNotification("0559876543", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Your assignment grades have been posted on Sakai."));
        service.add(new PushNotification("tok_device_98765", "New announcement from your department."));
        service.add(new EmailNotification("invalid-email-address", "This should fail validation."));

        System.out.println("=== Sending Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost (Valid Notifications): GHS %.2f%n%n", totalCost);

        System.out.println("=== Scheduling Eligible Notifications ===");
        service.scheduleAll("2026-12-15 08:00");
    }
}