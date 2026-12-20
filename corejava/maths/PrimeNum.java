package org.example.corejava.maths;

public class PrimeNum {
    public static void main(String[] args) {
        int n = 121;
        System.out.println(checkPrimeNum(n));
    }

    private static boolean checkPrimeNum(int n) {
        if(n<2){
            return false;
        }
        if(n%2 ==0){
           return n == 2;
        }
        for (int i = 3; (long)i * i < n; i=i+2) {
            if(n%i==0)
                return false;
        }
        return true;
    }
}
