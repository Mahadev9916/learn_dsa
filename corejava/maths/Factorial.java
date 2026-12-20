package org.example.corejava.maths;

import java.math.BigInteger;

public class Factorial {
    public static void main(String[] args) {
        int n = 3;
        System.out.println(factBig(n));
    }

    public static BigInteger factBig(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
}
