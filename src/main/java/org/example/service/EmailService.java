package org.example.service;

public class EmailService implements NotificationService {

    public void senMessage(String message) {
        System.out.println("sizin mesaj emaile gonderilmisdir: " + message);
    }
}
