// Name: Nkansah Stephen Darko | Student ID: 22462308 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543", "Reminder: ".repeat(20)));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new EmailNotification("wrong-address", "This should fail."));
        service.add(new PushNotification("tok_abc12345", "New assignment posted."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-20 08:00");
    }
}
