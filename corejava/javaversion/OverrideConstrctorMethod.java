package org.example.corejava.javaversion;

public class OverrideConstrctorMethod {
    public static void main(String[] args) {
        class Parent {
            Parent() { show(); }
            void show() { System.out.println("parent"); }
        }
        class Child extends Parent {
            String msg = "hello";
            void show() { System.out.println(msg); }   // prints null!
        }
        new Child();
    }
}
