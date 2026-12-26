package org.example.corejava.creationaldesignpattern;

public class EagerSingleton {
    private static final EagerSingleton instance = new EagerSingleton();

    private EagerSingleton(){}

    public static EagerSingleton getInstance(){
        return instance;
    }
}

/*Thread-safe, because the JVM guarantees class loading is safe.
It wastes memory if the object is never used.*/
