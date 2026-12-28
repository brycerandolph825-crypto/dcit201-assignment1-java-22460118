//Agyeman Randolph Kwesi
//22460118
//question 4

public class NotificationTest {
    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        String longMessage = "A".repeat(200);

        service.add(new SmsNotification("0241234567", "Lectures start on Monday"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your exam timetable has been released today"));
        service.add(new PushNotification("tok_abc12345", "Assignment due Friday"));
        service.add(new EmailNotification("wrongemail.com", "Hello"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        service.scheduleAll("2027-01-11 08:00");
    }
}