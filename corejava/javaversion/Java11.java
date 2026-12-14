package org.example.corejava.javaversion;

/*
The code is the same as Java 8, but Java 11 can run a single source file directly, without a separate javac step. It also supports var (added in Java 10).
*/
public class Java11 {
        public static void main(String[] args) {
            var message = "Hello, World!";
            System.out.println(message);
        }
}
