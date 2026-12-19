package org.example;

import org.example.Notification.EmailService;
import org.example.Notification.NotificationService;
import org.example.Notification.PopUpNotificationService;

public class OrderService {

    NotificationService notification;

    public OrderService(NotificationService notification){
        this.notification = notification;
    }
    public void PlaceOrder(){
        System.out.println("Oder placed");
        notification.SendNotification();
    }
}
