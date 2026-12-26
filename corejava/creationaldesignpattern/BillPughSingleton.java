package org.example.corejava.creationaldesignpattern;

public class BillPughSingleton {
    private BillPughSingleton(){}

    private static class Holder{
        private static final BillPughSingleton instance = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance(){
        return Holder.instance;
    }
}

//It is lazy, thread-safe, and needs no synchronized.
//The inner class loads only when getInstance() is first called.
//This is the most commonly recommended approach for normal classes.
