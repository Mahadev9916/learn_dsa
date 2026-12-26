package org.example.corejava.creationaldesignpattern;

import java.util.Arrays;
import java.util.List;

public class FactoryDesignPattern {
    public static void main(String[] args) {
        NotificationFactory.create("email").send("Hi");
        NotificationFactory.create("email", "sms").send("Order placed");
    }
    interface Notification { void send(String msg); }

    static class NotificationFactory{
        static Notification create(String type){
            return switch (type){
                case "email"-> msg -> {
                    System.out.println("Email: " + msg);
                };
                case "sms"-> msg -> {
                    System.out.println("SMS: " + msg);
                };
                default -> throw new IllegalStateException("Unexpected value: " + type);
            };
        }

        static Notification create(String... types){
            List<Notification> result = Arrays.stream(types).map(type -> create(type)).toList();
            return msg -> result.forEach(n->n.send(msg));
        }
    }
}
