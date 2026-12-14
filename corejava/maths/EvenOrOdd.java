package org.example.corejava.maths;

import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        String checkNum = (n%2==0) ? "even": "odd";
        System.out.println(checkNum);
//        IO.println("Hello, World!");
        scn.close();
    }
}
