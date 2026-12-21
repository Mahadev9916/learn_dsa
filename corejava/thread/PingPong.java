package org.example.corejava.thread;

public class PingPong {
    private static final Object lock = new Object();
    private static boolean pingTurn = true;
    public static void main(String[] args) {

        Thread ping = new Thread(()->{
            for (int i = 0; i <=5; i++) {
                synchronized (lock){
                    while (!pingTurn){
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.println("ping");
                    pingTurn = false;
                    lock.notifyAll();
                }
            }
        });

        Thread pong = new Thread(()->{
            for (int i = 0; i <=5; i++) {
                synchronized (lock){
                    while (pingTurn){
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }

                    }
                    System.out.println("pong");
                    pingTurn = true;
                    lock.notifyAll();
                }
            }
        });

        ping.start();
        pong.start();
    }
}
