package org.example.corejava.creationaldesignpattern;

public enum EnumSingleton {
    INSTANCE;

    public void doSomething() {
        System.out.println("Working...");
    }
}
// Usage: EnumSingleton.INSTANCE.doSomething();

//It is thread-safe, and it is safe against reflection and serialization attacks.
//This is the approach recommended by Joshua Bloch in Effective Java.
//The only limitation is that it can't extend another class (it can implement interfaces).