package org.example.service;

public class NoService implements NotificationService {
    @Override
    public void senMessage(String message) {
        System.out.println("Sizin secim uzre service yoxdur!");
    }
}
