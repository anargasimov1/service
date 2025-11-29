package org.example;


import org.example.constans.ServiceConstants;
import org.example.service.FactoryService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String key = scanner.nextLine();
        String message = scanner.nextLine();

        var service = FactoryService.sendMessage(key);
        service.senMessage(message);
//
//        ServiceConstants[] serviceConstants = ServiceConstants.values();
//        for (var value : serviceConstants) {
//            System.out.println(value);
    }

}



