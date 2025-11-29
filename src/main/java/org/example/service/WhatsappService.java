package org.example.service;

public class WhatsappService implements NotificationService {

    @Override
    public void senMessage(String message) {
        System.out.println("sizin mesaj whatsappa gonderilmisdir: " + message);
    }
}
