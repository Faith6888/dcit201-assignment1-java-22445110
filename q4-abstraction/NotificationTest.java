//Student Name - Faith Haruna
//Student ID - 22445110
//Question 4
public class NotificationTest {
    public static void main(String[] args) {
        String longMessage = "Lectures resume on Monday. ".repeat(8);
        SmsNotification sms = new SmsNotification("0241234567", "Your quiz will be  on Friday.");
        SmsNotification longSms = new SmsNotification("0559876543", longMessage);
        SmsNotification badSms = new SmsNotification("12345", "This one should fail.");
        EmailNotification email = new EmailNotification("student@st.ug.edu.gh", "Your results have been released on the portal.");
        PushNotification push = new PushNotification("tok_abc12345", "Class has moved to JQB 09.");

        NotificationService service = new NotificationService();
        service.add(sms);
        service.add(longSms);
        service.add(badSms);
        service.add(email);
        service.add(push);

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-11 08:00");
    }
}
