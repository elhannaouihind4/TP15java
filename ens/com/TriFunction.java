package ens.com;

import java.util.function.Function;

@FunctionalInterface
interface TriFunction1<A, B, C, R> {
    R apply(A a, B b, C c);
    
    default <V> TriFunction1<A, B, C, V> andThen(Function<? super R, ? extends V> after) {
        return (a, b, c) -> after.apply(this.apply(a, b, c));
    }
}

public class TriFunction {
    public static void main(String[] args) {
        TriFunction1<Integer, Integer, Integer, Integer> somme = (a, b, c) -> a + b + c;
        
        // Composition avec une fonction qui double le résultat
        TriFunction1<Integer, Integer, Integer, Integer> sommeDoublee = somme.andThen(n -> n * 2);
        
        System.out.println("Somme : " + somme.apply(5, 6, 5)); 
        System.out.println("Somme doublée : " + sommeDoublee.apply(5, 6, 5));
    }
}