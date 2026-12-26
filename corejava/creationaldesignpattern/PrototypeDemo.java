package org.example.corejava.creationaldesignpattern;

public class PrototypeDemo {
    public static void main(String[] args) throws InterruptedException {
        GameBotCharacter prototype = new GameBotCharacter("Template", 100); // loads once

        Runnable task = () -> {
            GameBotCharacter bot = prototype.createCustomClone();
            bot.setName(Thread.currentThread().getName());
            bot.addItem("shield");
            System.out.println(bot);
        };

        Thread t1 = new Thread(task, "Bot1");
        Thread t2 = new Thread(task, "Bot2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Prototype unchanged: " + prototype);
    }
}