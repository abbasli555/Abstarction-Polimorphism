package Task4;

import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
        ArrayList<Notification> notifications = new ArrayList<>();

        Notification notification = new EmailNotification();
        Notification notification1 = new PushNotification();
        Notification notification2 = new SmsNotification();

        notifications.add(notification);
        notifications.add(notification1);
        notifications.add(notification2);

        for (Notification n : notifications){
            n.send("MESSAGEE");
        }
    }
}
