package org.example.corejava.thread;

public class DaemonDemo {
    public static void main(String[] args) throws Exception {
        Thread heartbeat = new Thread(() -> {
            int n = 0;
            while (true) {
                System.out.println("Heartbeat " + (++n));
                try { Thread.sleep(2000); } catch (InterruptedException e) { return; }
            }
        });
        heartbeat.setDaemon(true);    // must be set before start()
        heartbeat.start();

        Thread.sleep(9500);//JVM exits when main ends.
        System.out.println("main ends");
    }
}
