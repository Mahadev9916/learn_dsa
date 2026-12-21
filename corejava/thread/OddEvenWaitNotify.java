package org.example.corejava.thread;

public class OddEvenWaitNotify {
    private int num = 1;
    private final int max;

    public OddEvenWaitNotify(int max) {
        this.max = max;
    }

    void print(boolean odd){
        synchronized (this){
            while (num<=max){
                while (num<=max && (num%2==0) == odd){
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                if(num>max) break;
                System.out.println("thread name "+Thread.currentThread().getName()+"  "+num);
                num++;
                notifyAll();
            }
            notifyAll();
        }
    }

    public static void main(String[] args) {
        OddEvenWaitNotify oddEvenWaitNotify = new OddEvenWaitNotify(14);
        new Thread(()-> oddEvenWaitNotify.print(true),"odd").start();
        new Thread(()-> oddEvenWaitNotify.print(false),"even").start();
    }
}
