package org.example.programming_principles;

interface NotificationSender {
    void sendNotification(String message);
}

class MailSender implements NotificationSender {
    @Override
    public void sendNotification(String message) {
        System.out.println("Отправка email: " + message);
    }
}

public class NotificationService {
    private final NotificationSender sender;

    public NotificationService(NotificationSender sender) {
        this.sender = sender;
    }

    public void sendNotification(String message) {
        sender.sendNotification(message);
    }
}

