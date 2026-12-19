package org.example.Notification;

public class EmailService implements NotificationService {
    @Override
    public void SendNotification(){
        System.out.println("Email Send");
    }
}
