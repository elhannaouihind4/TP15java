package ens.com;

import java.util.function.Function;
import java.util.function.BiFunction;

public class SyntaxeLambda {
    public static void main(String[] args) {
        Function<Integer, Integer> carre = n -> n * n;
        System.out.println("Carré de 6 : " + carre.apply(6));
        
        BiFunction<Integer, Integer, Integer> somme = (a, b) -> a + b;
        System.out.println("Somme de 4 et 5 : " + somme.apply(4, 5));
        
        Function<Integer, String> description = n -> {
            String res = "Valeur : " + n;
            return res;
        };
        System.out.println(description.apply(34));
    }
}