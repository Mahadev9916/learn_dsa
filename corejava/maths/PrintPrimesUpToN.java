package org.example.corejava.maths;

import java.util.ArrayList;
import java.util.List;

public class PrintPrimesUpToN {
    public static void main(String[] args) {
        int n = 11;
        List<Integer> prime = new ArrayList<>();
        boolean[] composite = new boolean[n+1];

        for (int i = 2; i <=n ; i++) {
            if(composite[i]){
                continue;
            }
            prime.add(i);
            for (int j = i*i; j <=n ; j=i+j) {
                composite[j]= true;
            }
        }
        System.out.println(prime);
    }
}
