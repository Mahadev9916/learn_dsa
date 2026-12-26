package org.example.corejava.creationaldesignpattern;

//Lazy Initialization
/*This works in a single-threaded environment but
can fail if two threads try to create the object at the same time.*/
public class LazySingleton {
    private static LazySingleton instance;

    private LazySingleton(){}

    /*The instance is created only when needed.
    Broken in multithreading. Two threads can both see null and create two objects.*/
    public static LazySingleton getInstance(){
        if(instance == null){
            instance = new LazySingleton();
        }
        return instance;
    }

   // It is safe, but every call takes a lock, even after the instance exists.
    public static synchronized LazySingleton getInstance1() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}






