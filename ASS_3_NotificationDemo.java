public class ASS_3_NotificationDemo {
     interface Notification { void send(); default void showStatus(){System.out.println("Notification status: ready");} }
     static class EmailNotification implements Notification { public void send(){System.out.println("Email notification sent");} }
     static class SMSNotification implements Notification { public void send(){System.out.println("SMS notification sent");} }
     static class AppNotification implements Notification { public void send(){System.out.println("App notification sent");} }
     public static void main(String[] args){Notification[] n={new EmailNotification(),new
     SMSNotification(),new AppNotification()};for(Notification x:n){x.send();x.showStatus();}}
 }
