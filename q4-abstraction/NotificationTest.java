// Name: Bess Kuukua Aseda Bassaw | ID: 22485193 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0244284867", "Lectures start at 8am."));
        service.add(new SmsNotification("0209872155", "Reminder: ".repeat(20)));
        service.add(new EmailNotification("bbassaw@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new PushNotification("tok_csd01122", "New notice from the faculty."));
        service.add(new EmailNotification("wrong-address", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-04 08:00");
    }
}
