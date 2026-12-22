package org.example.corejava.thread;

import java.util.concurrent.Semaphore;

public class ABCABC {
    public static void main(String[] args) throws InterruptedException {
        int rounds = 3;

        Semaphore semA = new Semaphore(1);   // A goes first
        Semaphore semB = new Semaphore(0);
        Semaphore semC = new Semaphore(0);
        Thread t1 = new Thread(()->{
            try {
                for (int i = 0; i <rounds; i++) {
                    semA.acquire();
                    System.out.println("A");
                    semB.release();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t2 = new Thread(()->{
            try {
                for (int i = 0; i <rounds; i++) {
                    semB.acquire();
                    System.out.println("B");
                    semC.release();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t3 = new Thread(()->{
            try {
                for (int i = 0; i <rounds; i++) {
                    semC.acquire();
                    System.out.println("C");
                    semA.release();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        t1.start();
        t2.start();
        t3.start();
    }
}
