package org.example.corejava.creationaldesignpattern;

public class DCLSingleton {

    private static volatile DCLSingleton instance;

    private DCLSingleton(){}

    public static DCLSingleton getInstance(){
        if(instance==null){
            synchronized (DCLSingleton.class){
                if(instance==null){
                    instance = new DCLSingleton();
                }
            }
        }
        return instance;
    }
}


//It locks only the first time, so it is fast and thread-safe.
//volatile is mandatory. Without it, the JVM may reorder instructions, and another thread could see a half-constructed object.