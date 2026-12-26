// Name: Dzah Kelvin Eli Kofi
// Student ID: 22479044
// DCIT 201 Assignment 1, Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543", "Reminder: ".repeat(20)));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your assignment one has been marked and is ready."));
        service.add(new PushNotification("tok_abc123456", "New notice posted."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 08:00");
    }
}
