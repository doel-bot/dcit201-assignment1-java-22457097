// Name: Elizabeth Dogbey | Student ID: 22457097 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Reminder: the DCIT 201 lab demo is on Friday. ".repeat(4);

        service.add(new SmsNotification("0241234567", "Class starts at 8am"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This one should fail"));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are ready"));
        service.add(new PushNotification("tok_abc12345", "New notice on the app"));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}