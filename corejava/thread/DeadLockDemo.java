package org.example.corejava.thread;

public class DeadLockDemo {
    public static void main(String[] args) throws InterruptedException {
        Account account1 = new Account();
        Account account2 = new Account();

        Thread t1 = new Thread(()->{
            synchronized (account1){
                System.out.println("Thread 1 with lock account 1");
                account1.checkBalance();
                synchronized (account2){
                    System.out.println("Thread 1 with lock account 2");
                    account2.checkBalance();
                }
            }
        });

        Thread t2 = new Thread(()->{
            synchronized (account2){
                System.out.println("Thread 2 with lock account 2");
                account2.checkBalance();
                synchronized (account1){
                    System.out.println("Thread 2 with lock account 1");
                    account1.checkBalance();
                }
            }
        });
//   change just order to resolve deadlock
//        Thread t2 = new Thread(()->{
//            synchronized (account1){
//                System.out.println("Thread 2 with lock account 2");
//                account1.checkBalance();
//                synchronized (account2){
//                    System.out.println("Thread 2 with lock account 1");
//                    account2.checkBalance();
//                }
//            }
//        });

        t1.start();
        t2.start();
        Thread.sleep(1000);
        System.out.println(t1.getState());
        System.out.println(t2.getState());
    }
}

class Account{
     public void checkBalance(){
         System.out.println("print balance");
     }

}
