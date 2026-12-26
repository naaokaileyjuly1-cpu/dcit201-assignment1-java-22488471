// Okantey Naa Okailey 22488471 Question 4: Abstraction
public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsMessage =
                "Dear students, please note that the end-of-semester timetable for the Faculty of "
                + "Engineering has been published on the student portal. Kindly verify your exam venues "
                + "and report any clashes before Friday.";

        // Valid SMS 
        service.add(new SmsNotification("0241234567", "Lecture moved to Room B2."));

        // Long SMS (> 160 chars -> 2 chunks -> GHS 0.10)
        service.add(new SmsNotification("0209876543", longSmsMessage));

        // Valid Email (free, schedulable)
        service.add(new EmailNotification("student@ug.edu.gh", "Lab manual uploaded."));

        // Valid Push (free, NOT schedulable)
        service.add(new PushNotification("tok_98a7bc65d4e3", "New quiz available."));

        // Invalid recipient (bad phone number)
        service.add(new SmsNotification("12345", "This should fail validation."));

        System.out.println("--- Sending Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-28 08:30");
    }
}

