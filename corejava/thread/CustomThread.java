package org.example.corejava.thread;

class MyThread extends Thread{
    public void run(){
        System.out.println("Mythread is running");
    }
}

class SecondThread extends Thread{
    public void run(){
        System.out.println("SecondThread is running");
    }
}

public class CustomThread{
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        SecondThread t2 = new SecondThread();
        t1.start();
        t2.start();
    }
}
