package org.example.corejava.creationaldesignpattern;

public class StrategyPattern {
    public static void main(String[] args) {
        // new Checkout(a -> System.out.println("UPI " + a)).complete(500);
    }
    interface Payment { void pay(int amount); }

    class Checkout {
        private final Payment payment;
        Checkout(Payment payment) { this.payment = payment; }
        void complete(int amount) { payment.pay(amount); }
    }
}
