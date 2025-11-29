package org.example.service;

import org.example.constans.ServiceConstants;

public class FactoryService {

    public static NotificationService sendMessage(String key) {

        ServiceConstants service = ServiceConstants.getValues(key.toLowerCase());

        switch (service) {
            case WHATSAPP_SERVICE -> {
                return new WhatsappService();
            }
            case EMAIL_SERVICE -> {
                return new EmailService();
            }
            case NONE -> {
                return new NoService();
            }
            default -> {
                return null;
            }
        }

    }

}
