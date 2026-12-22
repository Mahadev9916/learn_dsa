package org.example.corejava.thread;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorSubmitMethodCallable {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        Future<Integer> f1 = executorService.submit(()->{
            return 400;
        });

        Future<Integer> f2 = executorService.submit(()-> 400);

        Future<Integer> f3 = executorService.submit(()-> 200);

        int t1= f1.get();
        int t2= f2.get();
        int t3=f3.get();
        System.out.println(t1+t2+t3);
        executorService.shutdown();
    }
}
