package org.example.constans;

import java.util.HashMap;
import java.util.Map;

public enum ServiceConstants {
    WHATSAPP_SERVICE("whatsapp"), EMAIL_SERVICE("email"), NONE("none");

    private final String name;

    private static final Map<String, ServiceConstants> values = new HashMap<>();

    static {
        ServiceConstants[] constants = ServiceConstants.values();
        for (var value : constants) {
            values.put(value.getName(), value);
        }
    }

    ServiceConstants(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static ServiceConstants getValues(String key) {
        return values.getOrDefault(key, NONE);

    }
}
