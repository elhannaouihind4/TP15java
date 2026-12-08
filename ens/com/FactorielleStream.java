package ens.com;

import java.util.stream.IntStream;

public class FactorielleStream {
    public static void main(String[] args) {
        int n = 8;
        
        long factorielle = IntStream.rangeClosed(1, n)
            .reduce(1, (a, b) -> a * b);
        
        System.out.println(n + "! = " + factorielle);
    }
}