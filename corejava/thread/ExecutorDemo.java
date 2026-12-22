package org.example.corejava.thread;

import java.util.concurrent.Executor;

public class ExecutorDemo {
    public static void main(String[] args) {
        ExecutorImp executorImp = new ExecutorImp();
//        executorImp.execute(new MyThread1());


        executorImp.execute(new MyThread1("Task-1"));
        executorImp.execute(new MyThread1("Task-2"));
        executorImp.execute(new MyThread1("Task-3"));

        System.out.println("main finished submitting");
    }

}

class ExecutorImp implements Executor{

    @Override
    public void execute(Runnable command) {
        new Thread(command).start();// starts the task in new thread
    }
}

class MyThread1 implements Runnable{

    private final String name;

    MyThread1(String name) { this.name = name; }

    @Override
    public void run() {
//        System.out.println("Thread executed under an executor");
        System.out.println(name + " running on " + Thread.currentThread().getName());

    }
}