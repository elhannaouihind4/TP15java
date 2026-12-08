package ens.com;

import java.util.function.IntUnaryOperator;

public class CaptureLambda {
    public static void main(String[] args) {
        final int multiplicateur = 5;
        
        // Capture de la variable multiplicateur
        IntUnaryOperator multiplier = n -> n * multiplicateur;
        
        System.out.println("10 * 5 = " + multiplier.applyAsInt(10));
        
        // Erreur si on modifie multiplicateur ici :
        //multiplicateur = 10; // Erreur de compilation
        //System.out.println("10 * 5 = " + multiplier.applyAsInt(10));
    }
}
