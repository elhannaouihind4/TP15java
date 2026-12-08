package ens.com;

import java.util.function.Function;

public class Composition {
    public static void main(String[] args) {
        Function<Integer, Integer> doubler = n -> n * 2;
        Function<Integer, Integer> ajouterUn = n -> n + 1;
        
        // doubler puis ajouterUn
        Function<Integer, Integer> pipeline1 = doubler.andThen(ajouterUn);
        System.out.println("Pipeline 1 (7) : " + pipeline1.apply(7)); 
        
        // ajouterUn puis doubler
        Function<Integer, Integer> pipeline2 = doubler.compose(ajouterUn);
        System.out.println("Pipeline 2 (7) : " + pipeline2.apply(7)); 
    }
}