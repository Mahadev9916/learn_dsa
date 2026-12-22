package org.example.corejava.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExecuteMethod {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        executorService.execute(()->{
            System.out.println("thread name "+Thread.currentThread().getName());
        });

        executorService.execute(()->{
            System.out.println("thread name "+Thread.currentThread().getName());
        });

        executorService.execute(()->{
            System.out.println("thread name "+Thread.currentThread().getName());
        });

       executorService.shutdown();
    }
}
