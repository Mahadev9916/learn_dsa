package org.example.corejava.thread;

public class ABCWaitNotify {
    private static final Object lock = new Object();
    private static int count = 0;

    private static void print(String letter, int myTurn, int round){
        for (int i = 0; i < round; i++) {
            synchronized (lock){
                while(count!=myTurn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println(letter);
                count = (count+1)%3;
                lock.notifyAll();
            }
        }
    }

    public static void main(String[] args) {
        new Thread(()-> print("A", 0, 3)).start();
        new Thread(()-> print("B", 1, 3)).start();
        new Thread(()-> print("C", 2, 3)).start();
    }
}
