package org.example.corejava.thread;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorSubmitMethodRunnable {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        Future<?> f1 = executorService.submit(()->{
           System.out.println("thread name "+Thread.currentThread().getName());
        });

        Future<?> f2 = executorService.submit(()->{
            System.out.println("thread name "+Thread.currentThread().getName());
        });

        Future<?> f3 = executorService.submit(()->{
            System.out.println("thread name "+Thread.currentThread().getName());
        });

        f1.get();
        f2.get();
        f3.get();
        executorService.shutdown();
    }
}
